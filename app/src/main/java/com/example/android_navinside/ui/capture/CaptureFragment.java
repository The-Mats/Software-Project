package com.example.android_navinside.ui.capture;


import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;


import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Spinner;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

import com.example.android_navinside.model.Job;
import com.example.android_navinside.model.Node;
import com.example.android_navinside.R;
import com.example.android_navinside.databinding.FragmentCaptureBinding;
import com.example.android_navinside.model.Task;
import com.example.android_navinside.network.node.NodeRepository;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;


import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.CompletableObserver;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

@AndroidEntryPoint
public class CaptureFragment extends Fragment {
    @Inject
    NodeRepository nodeRepository;
    private Spinner spinnerPointType ;
    private Spinner spinnerDirectionIcon;
    private Spinner spinnerSelectWaypoint;
    private ImageButton imageAddQrButton;
    private ImageButton imageAddPicture;
    private  Button addPointButton;
    private CaptureViewModel captureViewModel;
 //   private View cameraView;
    private TextInputEditText textInputObjName;
    private TextInputLayout nameInputLayout;
    private FragmentCaptureBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, Bundle savedInstanceState) {
        captureViewModel = new ViewModelProvider(this).get(CaptureViewModel.class);
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_capture, container, false);
    //    binding.setViewModel(captureViewModel);
     //   binding.setLifecycleOwner(this);
        // Spinner
        spinnerPointType = binding.spinnerPointType;
        spinnerDirectionIcon = binding.spinnerDirectionIcon;
        spinnerSelectWaypoint = binding.spinnerSelectWaypoint;

        // Buttons
        addPointButton = binding.addPointButton;
        imageAddQrButton = binding.imageAddQr;
        imageAddPicture = binding.imageAddPicture;

        // CardView
        CardView cardViewQrCode = binding.cardViewQrCode;

        // Text
        EditText editTextNumber = binding.editTextNumber;

        textInputObjName = binding.textInputObjName;
        nameInputLayout = binding.nameInputLayout;

        /*
        might not need that anymore.
        // Camera
        cameraView = binding.cameraView;
        ImageView photoImageView = binding.photoImageView;
        */

        // OnClickListener to open the camera for Qr-Code
        imageAddQrButton.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v){
                Navigation.findNavController(v).navigate(R.id.action_navigation_capture_to_qrCodeFragment);
            }
        });
        // OnClickListener to open the camera for Photos
        imageAddPicture.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v) {
                Navigation.findNavController(v).navigate(R.id.action_navigation_capture_to_navigation_camera);
            }
        });

        // make the button addPointButton always visible if not changed
        addPointButton.setVisibility(View.VISIBLE);

        // ArrayAdapter for spinnerPointType
        ArrayAdapter<CharSequence> pointTypeAdapter = ArrayAdapter.createFromResource(
                requireContext(),
                R.array.spinner_items,
                android.R.layout.simple_spinner_item
        );
        pointTypeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPointType.setAdapter(pointTypeAdapter);

        // ArrayAdapter for spinnerDirectionIcon
        ArrayAdapter<CharSequence> directionIconAdapter = ArrayAdapter.createFromResource(
                requireContext(),
                R.array.direction_icons,
                android.R.layout.simple_spinner_item
        );
        directionIconAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDirectionIcon.setAdapter(directionIconAdapter);

        // ArrayAdapter for spinnerSelectWaypoint
        ArrayAdapter<String> selectWaypointAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, new ArrayList<>());
        selectWaypointAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSelectWaypoint.setAdapter(selectWaypointAdapter);
        captureViewModel.waypointItems.observe(getViewLifecycleOwner(), new Observer<List>() {
            @Override
            public void onChanged(List items) {
            // Update the Spinner adapter with the new data
            selectWaypointAdapter.clear();
            selectWaypointAdapter.addAll(items);
            selectWaypointAdapter.notifyDataSetChanged();
        }
         });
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
                captureViewModel.onSpinnerItemSelected(R.id.spinner_direction_icon,selectedItem);
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
        spinnerSelectWaypoint.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectItemView, int position, long id) {
                String selectedItem = parentView.getItemAtPosition(position).toString();
                captureViewModel.onSpinnerItemSelected(R.id.spinner_select_waypoint, selectedItem);
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });


        // TextWatcher to overwrite the text hint for the Object Name
        textInputObjName.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // Not needed, but you can implement it if required
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // Check if text is entered
                if (s.length() > 0) {
                    nameInputLayout.setHint(null); // Hide the hint
                } else {
                    nameInputLayout.setHint("Objektbezeichnung"); // Show the hint
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Not needed, but you can implement it if required
            }
        });


        return binding.getRoot();
    }

    // Custom method to set QR code data
    public void setQrCodeData(String qrCodeData) {

        // For example, you can update a TextView with the QR code data
        TextView qrCodeTextView = binding.textAddQr;
        qrCodeTextView.setText(qrCodeData);

    }
    /* Use to destroy view, needs to be implemented in a method else text wont get saved when taking pictures
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
    */
    // Method to update the list of items (e.g., when adding a new item)
    private void updateWaypointList(String newItem) {
        List<String> currentList = captureViewModel.waypointItems.getValue();
        if (currentList == null) {
            currentList = new ArrayList<>();
        }
        currentList.add(newItem);
        captureViewModel.waypointItems.setValue(currentList); // Update LiveData
    }
    // Method to remove an item from the list
    private void removeWaypointItem(int position) {
        List<String> currentList = captureViewModel.waypointItems.getValue();
        if (currentList != null && position >= 0 && position < currentList.size()) {
            currentList.remove(position);
            captureViewModel.waypointItems.setValue(currentList); // Update LiveData
        }
    }
}
