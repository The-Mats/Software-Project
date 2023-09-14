package com.example.android_navinside.ui.capture;

import android.widget.ArrayAdapter;
import android.widget.AdapterView;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.core.Camera;
import androidx.camera.view.PreviewView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.Preview;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.android_navinside.R;

import java.io.File;
import java.util.concurrent.ExecutionException;

import com.example.android_navinside.R;
import com.google.common.util.concurrent.ListenableFuture;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class CameraFragment extends Fragment {
    private PreviewView previewView;

    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.preview, container, false);
               //camera
                previewView = root.findViewById(R.id.previewView);
                // maybe swap requireContext() for this
                cameraProviderFuture = ProcessCameraProvider.getInstance(this);

                cameraProviderFuture.addListener(() -> {
                    try {
                        ProcessCameraProvider cameraProvider = cameraProviderFuture.get();
                        bindPreview(cameraProvider);
                    } catch (ExecutionException | InterruptedException e) {
                        // Handle exceptions
                    }
                    // maybe swap requireContext() for this
                }, ContextCompat.getMainExecutor(requireContext()));

          /* view.findViewById(R.id.image_add_picture).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        takePhoto();
                    }
                });
                */
        return root;
    }

        void bindPreview(@NonNull ProcessCameraProvider cameraProvider){
        Preview preview = new Preview.Builder().build();

        CameraSelector cameraSelector = new CameraSelector.Builder()
                .requireLensFacing(CameraSelector.LENS_FACING_BACK)
                .build();

        preview.setSurfaceProvider(previewView.getSurfaceProvider());

        Camera camera = cameraProvider.bindToLifecycle(this, cameraSelector, preview);
    }

       private void startCamera() {
                ListenableFuture<ProcessCameraProvider> cameraProviderFuture =
                ProcessCameraProvider.getInstance(requireContext());


        cameraProviderFuture.addListener(() -> {
            try {
                ProcessCameraProvider cameraProvider = cameraProviderFuture.get();

                Preview preview = new Preview.Builder().build();
                preview.setSurfaceProvider(viewFinder.createSurfaceProvider());

                imageCapture = new ImageCapture.Builder().setCaptureMode(ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY)
                        .build();

                CameraSelector cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA;

                try {
                    cameraProvider.unbindAll();
                    cameraProvider.bindToLifecycle(
                            this, cameraSelector, preview, imageCapture);
                } catch (Exception exc) {
                    // Handle exceptions
                }
            } catch (ExecutionException | InterruptedException e) {
                // Handle exceptions that occurred during camera provider initialization
                e.printStackTrace(); // You can log the exception or take other appropriate actions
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
                        // Handle the saved image URI, e.g., display it or save it to your database
                    }

                    @Override
                    public void onError(@NonNull ImageCaptureException exception) {
                        // Handle capture error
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

}
