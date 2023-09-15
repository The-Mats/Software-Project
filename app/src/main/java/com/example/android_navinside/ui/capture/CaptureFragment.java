package com.example.android_navinside.ui.capture;


import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;


import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;

import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.Spinner;

import com.example.android_navinside.R;
import com.example.android_navinside.databinding.FragmentCaptureBinding;


import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class CaptureFragment extends Fragment {

    private Spinner spinnerPointType ;
    private Spinner spinnerDirectionIcon;
    private Spinner spinnerSelectWaypoint;
    private ImageButton imageAddQrButton;
    private CaptureViewModel viewModel;
    private View cameraView;


            public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, Bundle savedInstanceState) {

                View root = inflater.inflate(R.layout.fragment_capture, container, false);

                // Spinner
                spinnerPointType = root.findViewById(R.id.spinner_point_type);
                spinnerDirectionIcon = root.findViewById(R.id.spinner_direction_icon);
                spinnerSelectWaypoint = root.findViewById(R.id.spinner_select_waypoint);

                // Buttons
                Button addPointButton = root.findViewById(R.id.add_point_button);
                imageAddQrButton = root.findViewById(R.id.image_add_qr);

                // CardView
                CardView cardViewQrCode = root.findViewById(R.id.cardView_QrCode);

                // Text
                EditText editTextNumber = root.findViewById(R.id.editTextNumber);

                cameraView = root.findViewById(R.id.cameraView);

                imageAddQrButton.setOnClickListener(new View.OnClickListener(){
                    public void onClick(View v){
                        cameraView.setVisibility(View.VISIBLE);
                        openCamera();
                    }
                });

                addPointButton.setVisibility(View.VISIBLE);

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

                            cardViewQrCode.setVisibility(View.VISIBLE);
                            editTextNumber.setVisibility(View.GONE);
                        } else if ("Ende".equals(selectedItem)) {

                            cardViewQrCode.setVisibility(View.GONE);
                            editTextNumber.setVisibility(View.VISIBLE);
                        } else {

                            cardViewQrCode.setVisibility(View.GONE);
                            editTextNumber.setVisibility(View.GONE);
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
            private void openCamera() {
                CameraFragment cameraFragment = new CameraFragment();
                requireActivity().getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.cameraView,cameraFragment)
                        .addToBackStack(null)
                        .commit();
            }

}
