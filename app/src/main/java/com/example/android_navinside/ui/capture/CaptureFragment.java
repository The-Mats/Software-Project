package com.example.android_navinside.ui.capture;


import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.Camera;
//import androidx.camera.view.PreviewView;
import androidx.fragment.app.Fragment;

import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.Preview;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;



import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import com.example.android_navinside.R;
import com.google.common.util.concurrent.ListenableFuture;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class CaptureFragment extends Fragment {

    private Spinner spinnerPointType ;
    private Spinner spinnerDirectionIcon;
    private Spinner spinnerSelectWaypoint;
    private CaptureViewModel viewModel;
    private ImageCapture imageCapture;
    private File outputDirectory;
    private Executor cameraExecutor;
    private ListenableFuture<ProcessCameraProvider> cameraProviderFuture;




            public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, Bundle savedInstanceState) {

                View root = inflater.inflate(R.layout.fragment_capture, container, false);

                spinnerPointType = root.findViewById(R.id.spinner_point_type);
                Button addPointButton = root.findViewById(R.id.add_point_button);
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
                        if ("Wartungsobjekt".equals(selectedItem)) {
                            addPointButton.setVisibility(View.VISIBLE);
                        } else {
                            addPointButton.setVisibility(View.GONE);
                        }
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
                });

                return root;
            }

}
