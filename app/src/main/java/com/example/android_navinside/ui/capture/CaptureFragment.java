package com.example.android_navinside.ui.capture;


import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;


import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import android.util.Log;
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

import com.example.android_navinside.model.Edge;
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
    //@todo change title from address to address of the job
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
    private int positionStart;
    private int positionMaintenanceObj;
    private int positionWaypoint;
    private int positionEdge;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, Bundle savedInstanceState) {
        Log.d("onCreateView", "onCreateView aufgerufen" );
        captureViewModel = new ViewModelProvider(this).get(CaptureViewModel.class);
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_capture, container, false);
    //    binding.setViewModel(captureViewModel);
     //   binding.setLifecycleOwner(this);
        // Spinner
        spinnerPointType = binding.spinnerPointType;
        spinnerDirectionIcon = binding.spinnerDirectionIcon;
        spinnerSelectWaypoint = binding.spinnerSelectWaypoint;

        positionWaypoint = 0;
        positionMaintenanceObj = 1;
        positionEdge =2;

        // Buttons
        addPointButton = binding.addPointButton;
        imageAddQrButton = binding.imageAddQr;
        imageAddPicture = binding.imageAddPicture;

        // CardView
        CardView cardViewQrCode = binding.cardViewQrCode;

        // Text
        EditText editTextNumber = binding.editTextNumber;
        EditText textInputDescription = binding.textInputDescription;
        textInputObjName = binding.textInputObjName;
        nameInputLayout = binding.nameInputLayout;
        TextView textAddPicture = binding.textAddPicture;
        TextView textAddQr = binding.textAddQr;
        /*
        might not need that anymore.
        // Camera
        cameraView = binding.cameraView;
        ImageView photoImageView = binding.photoImageView;
        */

        // OnClickListener to open the camera for Qr-Code
        imageAddQrButton.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v){
                captureViewModel.updateNodeDesciption(String.valueOf(textInputDescription.getText()));
                Log.d("textInputDesc", "Text Changed" + String.valueOf(textInputDescription.getText()));
                Navigation.findNavController(v).navigate(R.id.action_navigation_capture_to_qrCodeFragment);
            }
        });
        // OnClickListener to open the camera for Photos
        imageAddPicture.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v) {
                captureViewModel.updateNodeDesciption(String.valueOf(textInputDescription.getText()));
                Log.d("textInputDesc", "Text Changed" + String.valueOf(textInputDescription.getText()));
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



        spinnerPointType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectItemView, int position, long id) {
                String selectedItem = parentView.getItemAtPosition(position).toString();

                if ("Wartungsobjekt".equals(selectedItem)) {
                    binding.textInputDescription.setText(null);
                    binding.textInputObjName.setText(null);

                    //needs to be changed once I figure out how to deal with images
                    // binding.textAddPicture.setText("Photo has been set" + node.getImage());
                    binding.textAddQr.setText("Qr-Code hinzufügen:");
                    cardViewQrCode.setVisibility(View.VISIBLE);
                    editTextNumber.setVisibility(View.GONE);
                    textInputObjName.setEnabled(false);
                    captureViewModel.requestAllMaintenanceObj();
                    captureViewModel.maintenanceObjItems.observe(getViewLifecycleOwner(), new Observer<List<Node>>() {
                        @Override
                        public void onChanged(List<Node> items) {
                            // Update the Spinner adapter with the new data
                            List<String> itemMaintenanceObjNames = new ArrayList<>();
                            for(Node node : items){
                                if(node.getMaintenanceObject()) {
                                    itemMaintenanceObjNames.add(node.getName() + " " + node.getId());
                                }}
                            selectWaypointAdapter.clear();
                            selectWaypointAdapter.addAll(itemMaintenanceObjNames);
                            selectWaypointAdapter.notifyDataSetChanged();
                        }
                    });
                    spinnerSelectWaypoint.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener(){
                        public void onItemSelected(AdapterView<?> parentView, View selectItemView, int position, long id) {
                            String selectedItem = parentView.getItemAtPosition(position).toString();

                            captureViewModel.setCurrentNode(captureViewModel.maintenanceObjItems.getValue().get(position));
                        }
                        public void onNothingSelected(AdapterView<?> adapterView){

                        }
                    });
                    captureViewModel.currentNode().observe(getViewLifecycleOwner(), new Observer<Node>() {
                        @Override
                        public void onChanged(Node node) {
                            if(node.getMaintenanceObject()){
                                spinnerPointType.setSelection(positionMaintenanceObj);
                                binding.textInputDescription.setText(node.getDescription());
                                binding.textInputObjName.setText(node.getName());

                                //needs to be changed once I figure out how to deal with images
                                // binding.textAddPicture.setText("Photo has been set" + node.getImage());
                                binding.textAddQr.setText(node.getQrURL());
                            }else{
                                spinnerPointType.setSelection(positionWaypoint);
                                binding.textInputDescription.setText(node.getDescription());
                                binding.textInputObjName.setText(node.getName());
                                //needs to be changed once I figure out how to deal with images
                                // binding.textAddPicture.setText("Photo has been set" + node.getImage());
                            }
                        }
                    });

                } else if ("Weg".equals(selectedItem)) {
                    binding.textInputDescription.setText(null);
                    binding.textInputObjName.setText(null);
                    cardViewQrCode.setVisibility(View.GONE);
                    editTextNumber.setVisibility(View.VISIBLE);
                    textInputObjName.setEnabled(true);
                    captureViewModel.requestAllWaypoints();
                    captureViewModel.edgeItems.observe(getViewLifecycleOwner(), new Observer<List<Edge>>() {
                        @Override
                        public void onChanged(List<Edge> items) {
                            // Update the Spinner adapter with the new data
                            List<String> itemObjNames = new ArrayList<>();
                            for(Edge edge : items) {
                                itemObjNames.add(edge.getId().toString());
                            }
                            selectWaypointAdapter.clear();
                            selectWaypointAdapter.addAll(itemObjNames);
                            selectWaypointAdapter.notifyDataSetChanged();
                        }
                    });

                } else if("Wegpunkt".equals(selectedItem)){
                    binding.textInputDescription.setText(null);
                    binding.textInputObjName.setText(null);
                    cardViewQrCode.setVisibility(View.GONE);
                    editTextNumber.setVisibility(View.GONE);
                    textInputObjName.setEnabled(true);
                    captureViewModel.requestAllWaypoints();
                    captureViewModel.waypointItems.observe(getViewLifecycleOwner(), new Observer<List<Node>>() {
                        @Override
                        public void onChanged(List<Node> items) {
                            // Update the Spinner adapter with the new data
                            List<String> itemObjNames = new ArrayList<>();
                            for(Node node : items){
                                if(node.getMaintenanceObject() == false) {
                                    itemObjNames.add(node.getName() + " " + node.getId());
                                }}
                            selectWaypointAdapter.clear();
                            selectWaypointAdapter.addAll(itemObjNames);
                            selectWaypointAdapter.notifyDataSetChanged();
                        }
                    });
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
 /*   // Method to update the list of items (e.g., when adding a new item)
    private void updateWaypointList(String newItem) {
        List<Node> currentList = captureViewModel.waypointItems.getValue();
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
    }*/
}
