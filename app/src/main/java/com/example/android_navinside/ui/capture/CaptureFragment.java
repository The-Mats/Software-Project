package com.example.android_navinside.ui.capture;


import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.Preview;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.core.content.ContextCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import androidx.lifecycle.ViewModelProvider;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import com.example.android_navinside.R;

/*
public class CaptureFragment extends Fragment {

    private Spinner spinner;
    private CaptureViewModel viewModel;
    private ImageCapture imageCapture;
    private File outputDirectory;
    private Executor cameraExecutor;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup containter, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_capture, containter, false);

        // Initialize CameraX
        //cameraExecutor = Executors.newSingleThreadExecutor();
        //outputDirectory = getOutputDirectory();
        //startCamera();

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                requireContext(),
                R.array.spinner_items,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View selectItemView, int position, long id) {
                String selectedItem = adapterView.getItemAtPosition(position).toString();
                viewModel.onSpinnerItemSelected(selectedItem);
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
        view.findViewById(R.id.image_add_picture).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                takePhoto();
            }
        });
        return view;

    }

}

}   private void startCamera() {
        ProcessCameraProvider cameraProviderFuture = ProcessCameraProvider.getInstance(requireContext());

        cameraProviderFuture.addListener(() -> {
            ProcessCameraProvider cameraProvider = cameraProviderFuture.get();

            Preview preview = new Preview.Builder().build();
            preview.setSurfaceProvider(viewFinder.createSurfaceProvider());

            imageCapture = new ImageCapture.Builder().build();

            CameraSelector cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA;

            try {
                cameraProvider.unbindAll();
                cameraProvider.bindToLifecycle(
                        this, cameraSelector, preview, imageCapture);
            } catch (Exception exc) {
                // Handle exceptions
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
*/