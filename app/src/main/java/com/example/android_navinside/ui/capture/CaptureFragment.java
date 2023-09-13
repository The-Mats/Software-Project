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

public class CaptureFragment extends Fragment {

    private Spinner spinnerPointType;
    private Spinner spinnerDirectionIcon;
    private Spinner spinnerSelectWaypoint;
    private CaptureViewModel viewModel;
    private ImageCapture imageCapture;
    private File outputDirectory;
    private Executor cameraExecutor;
    // Initialize CameraX
    //cameraExecutor = Executors.newSingleThreadExecutor();
    //outputDirectory = getOutputDirectory();
    //startCamera();
    ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(

    public class CaptureFragment extends Fragment {

        private Spinner spinnerPointType;
        private Spinner spinnerDirectionIcon;
        private Spinner spinnerSelectWaypoint;
        private CaptureViewModel viewModel;

        package com.example.android_navinside.ui.capture;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import com.example.android_navinside.R;


        public class CaptureFragment extends Fragment {

            private Spinner spinnerPointType;
            private Spinner spinnerDirectionIcon;
            private Spinner spinnerSelectWaypoint;
            private CaptureViewModel viewModel;
            public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, Bundle savedInstanceState) {
                View root = inflater.inflate(R.layout.fragment_capture, container, false);

                spinnerPointType = root.findViewById(R.id.spinner_point_type);
                spinnerDirectionIcon = root.findViewById(R.id.spinner_direction_icon);
                spinnerSelectWaypoint = root.findViewById(R.id.spinner_select_waypoint);

                ArrayAdapter<CharSequence> pointTypeAdapter = ArrayAdapter.createFromResource(
                        requireContext(),
                        R.array.spinner_items,
                        android.R.layout.simple_spinner_item
                );
                pointTypeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinnerPointType.setAdapter(pointTypeAdapter);

                ArrayAdapter<CharSequence> directionIconAdapter = ArrayAdapter.createFromResource(
                        requireContext(),
                        R.array.direction_icons,
                        android.R.layout.simple_spinner_item
                );
                directionIconAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinnerDirectionIcon.setAdapter(directionIconAdapter);

                ArrayAdapter<CharSequence> selectWaypointAdapter = ArrayAdapter.createFromResource(
                        requireContext(),
                        R.array.spinner_select_waypoint, // Use the correct array resource for select waypoint
                        android.R.layout.simple_spinner_item
                );
                selectWaypointAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinnerSelectWaypoint.setAdapter(selectWaypointAdapter);

                viewModel = new ViewModelProvider(this).get(CaptureViewModel.class);

                spinnerPointType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> parentView, View selectItemView, int position, long id) {
                        String selectedItem = parentView.getItemAtPosition(position).toString();
                        viewModel.onSpinnerItemSelected(R.id.spinner_point_type,selectedItem);
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> adapterView) {

                    }
                });
                spinnerDirectionIcon.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
               @Override
               public void onItemSelected(AdapterView<?> parentView, View selectItemView, int position, long id) {
                   String selectedItem = parentView.getItemAtPosition(position).toString();
                   viewModel.onSpinnerItemSelected(R.id.spinner_direction_icon,selectedItem);
               }

               @Override
               public void onNothingSelected(AdapterView<?> adapterView) {

               }
           }
                );
                spinnerSelectWaypoint.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> parentView, View selectItemView, int position, long id) {
                        String selectedItem = parentView.getItemAtPosition(position).toString();
                        viewModel.onSpinnerItemSelected(R.id.spinner_select_waypoint, selectedItem);
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> adapterView) {

                    }
                }); view.findViewById(R.id.capture_button).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        takePhoto();
                    }
                });
                return root;
            }
        }
    }
    private void startCamera() {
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
