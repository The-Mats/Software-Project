package com.example.android_navinside.ui.capture;

import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;

import android.content.pm.PackageManager;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;


import androidx.camera.view.PreviewView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;

import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.Preview;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.fragment.NavHostFragment;


import android.Manifest;
import com.example.android_navinside.R;

import java.io.File;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import com.google.common.util.concurrent.ListenableFuture;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class CameraFragment extends Fragment {
    private PreviewView previewView;
    private ImageCapture imageCapture;
    private ImageView photoImageView;
    private File outputDirectory;
    private CaptureViewModel captureViewModel;
    private byte[] byteArray;


    private static final int CAMERA_PERMISSION_CODE = 100;
    private Executor cameraExecutor = Executors.newSingleThreadExecutor();
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.preview, container, false);
        Bundle bundle = getArguments();
        captureViewModel = new ViewModelProvider(this).get(CaptureViewModel.class);
        Log.d("onCreateView Camera", "" + captureViewModel);

        previewView = root.findViewById(R.id.previewView);
        outputDirectory = getOutputDirectory();
        photoImageView = root.findViewById(R.id.photoImageView);

        if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            // Permission not granted, request it from the user
            ActivityCompat.requestPermissions(requireActivity(), new String[]{Manifest.permission.CAMERA}, CAMERA_PERMISSION_CODE);
        } else {
            // Permission already granted, you can proceed with camera initialization
            startCamera();
        }
        root.findViewById(R.id.captureButton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                takePhoto();
            }

        });

        NavController navController = NavHostFragment.findNavController(this);

        // Button OnClickListener to add picture to object
       root.findViewById(R.id.addToObjButton).setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                Toast.makeText(requireContext(), "Das Bild wurde hinzugefügt", Toast.LENGTH_SHORT).show();
                navController.getPreviousBackStackEntry().getSavedStateHandle().set("image", byteArray);
                Navigation.findNavController(v).navigateUp();
            }
        });
        return root;
    }
    public void  onViewCreated(@NonNull View view, @Nullable Bundle savedInsanceState){
        super.onViewCreated(view, savedInsanceState);
        startCamera();
    }

       private void startCamera() {
        ListenableFuture<ProcessCameraProvider> cameraProviderFuture =
                ProcessCameraProvider.getInstance(requireContext());

        cameraProviderFuture.addListener(() -> {
            try {
                ProcessCameraProvider cameraProvider = cameraProviderFuture.get();

                Preview preview = new Preview.Builder().build();
                preview.setSurfaceProvider(previewView.getSurfaceProvider());

                imageCapture = new ImageCapture.Builder().setCaptureMode(ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY)
                        .build();

                CameraSelector cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA;

                    cameraProvider.unbindAll();
                    cameraProvider.bindToLifecycle(
                            this, cameraSelector, preview, imageCapture);

            } catch (ExecutionException | InterruptedException e) {
                // Handle exceptions that occurred during camera provider initialization
                e.printStackTrace(); // You can log the exception or take other appropriate actions
                Toast.makeText(requireContext(),"Camera initialization failed", Toast.LENGTH_SHORT).show();
            }
        }, ContextCompat.getMainExecutor(requireContext()));
    }

    private void takePhoto() {
        ImageCapture imageCapture = this.imageCapture;

        if (imageCapture == null) {
            return;
        }

        File photoFile = new File(
                outputDirectory,
                new SimpleDateFormat(
                        "yyyy-MM-dd-HH-mm-ss-SSS", Locale.US)
                        .format(System.currentTimeMillis()) + ".jpg"
        );

        ImageCapture.OutputFileOptions outputOptions =
                new ImageCapture.OutputFileOptions.Builder(photoFile).build();

        imageCapture.takePicture(
                outputOptions, cameraExecutor, new ImageCapture.OnImageSavedCallback() {
                    @Override
                    public void onImageSaved(ImageCapture.OutputFileResults outputFileResults) {
                        requireActivity().runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(requireContext(), "Photo saved", Toast.LENGTH_SHORT).show();

                                // After capturing the photo successfully
                                Button captureButton = requireView().findViewById(R.id.captureButton);
                                captureButton.setVisibility(View.INVISIBLE);

                                // Make the camera invisible
                                previewView.setVisibility(View.INVISIBLE);

                                photoImageView.setVisibility(View.VISIBLE);
                               // byteArray = convertImageToByteArray(photoFile);
                               // Log.d("ByteArrayCheck",Byte.toString(byteArray[100]) );
                                Bitmap bitmap = BitmapFactory.decodeFile(photoFile.getAbsolutePath());
                                Log.d("ByteArrayCheck","The bitmap"+bitmap );
                               // Rotate the bitmap by 90 degrees
                                Matrix matrix = new Matrix();
                                matrix.postRotate(90);
                                Bitmap rotatedBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);

                                photoImageView.setImageBitmap(rotatedBitmap);
                                Log.d("rotatedBitmap", rotatedBitmap.toString());
                                // Convert the Bitmap to a byte array
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                rotatedBitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                                Log.d("rotatedBitmap", rotatedBitmap.toString()+"Bitmap");
                                byteArray = byteArrayOutputStream.toByteArray();



                                Log.d("ByteArrayCheck","Test"+ byteArray);
                                // Show the addToObjButton
                                Button addToObjButton = requireView().findViewById(R.id.addToObjButton);
                                addToObjButton.setVisibility(View.VISIBLE);

                                captureViewModel.setImage(byteArray);
                                // captureViewModel.setImage(byteArray);
                                Log.d("CameraFragment","byteArry has been set" + byteArray);
                            }
                        });
                    }

                    @Override
                    public void onError(@NonNull ImageCaptureException exception) {
                        requireActivity().runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(requireContext(), "Capture failed: " + exception.getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        });
                    }
                });
    }

    private File getOutputDirectory() {
        File mediaDir = requireContext().getExternalMediaDirs()[0];
        File appDir = new File(mediaDir, getResources().getString(R.string.app_name));
        if (!appDir.exists()) {
            appDir.mkdir();
        }
        return appDir;
    }
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == CAMERA_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Camera permission granted, proceed with camera initialization
                startCamera();
            } else {
                // Camera permission denied, handle this situation (e.g., show a message to the user)
                Toast.makeText(requireContext(), "Camera permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }
    private byte[] convertImageToByteArray(File imageFile) {
        try {
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            java.io.FileInputStream fis = new java.io.FileInputStream(imageFile);
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
            fis.close();
            return outputStream.toByteArray();
        } catch (Exception e) {
            Log.e("CameraX", "Error converting image to byte array: " + e.getMessage(), e);
            return null;
        }
    }
}
