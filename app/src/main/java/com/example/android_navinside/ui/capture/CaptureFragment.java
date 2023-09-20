package com.example.android_navinside.ui.capture;


import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;


import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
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
import androidx.fragment.app.FragmentManager;
import androidx.navigation.fragment.NavHostFragment;

import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Spinner;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

import com.example.android_navinside.model.Edge;
import com.example.android_navinside.model.Job;
import com.example.android_navinside.model.Location;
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
    public Spinner spinnerPointType ;
    public Spinner spinnerSelectWaypoint;
    private ImageButton imageAddQrButton;
    private ImageButton imageAddPicture;
    private  Button addPointButton;
    private CaptureViewModel captureViewModel;
    QrCodeViewModel qrCodeViewModel;
 //   private View cameraView;
    private TextInputEditText textInputObjName;
    private TextInputLayout nameInputLayout;
    private TextView textBuilding;
    private FragmentCaptureBinding binding;
    private int positionStart;
    private int positionMaintenanceObj;
    private int positionWaypoint;
    private int positionEdge;
    private int spinnerWaypointPosition = -1; // Initialize with an invalid position
    private int spinnerPointTypePosition = -1; // Initialize with an invalid position

    public Bundle qrBundle;
    public Bundle modifiedQrBundle;
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, Bundle savedInstanceState) {
        Log.d("onCreateView", "onCreateView aufgerufen" );
        captureViewModel = new ViewModelProvider(this).get(CaptureViewModel.class);
        qrCodeViewModel = new ViewModelProvider(this).get(QrCodeViewModel.class);

        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_capture, container, false);

        // TODO muss eig getArguments
        Bundle bundle = new Bundle();

        NavController navController = NavHostFragment.findNavController(this);
        MutableLiveData<String> liveData = navController.getCurrentBackStackEntry()
                .getSavedStateHandle()
                .getLiveData("qrcode");
        liveData.observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String s) {
                Log.d("CaptureFragmentQRgetet", s);
                navController.getCurrentBackStackEntry()
                        .getSavedStateHandle();
            }
        });


    //    binding.setViewModel(captureViewModel);
     //   binding.setLifecycleOwner(this);
        // Spinner
        spinnerPointType = binding.spinnerPointType;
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
        EditText textInputDescription = binding.textInputDescription;
        textInputObjName = binding.textInputObjName;
        nameInputLayout = binding.nameInputLayout;
        TextView textAddPicture = binding.textAddPicture;
        TextView textAddQr = binding.textAddQr;
        textBuilding = binding.textBuilding;
        TextView textQrScanned = binding.textQrScanned;

        //-------InitView----------------------------------

        //TODO inhalt des bundles definieren, muss geändert werden auf jobid

        bundle.putLong("JobID", 1L);

        if (captureViewModel.currentTask.getValue() != null) {
            if (bundle.getLong("JobID") != captureViewModel.currentTask.getValue().getId()) {
                captureViewModel.getTask();
            }
        } else {
            captureViewModel.setTaskId(bundle.getLong("JobID"));
            captureViewModel.getTask();
        }


        /*
        might not need that anymore.
        // Camera
        cameraView = binding.cameraView;
        ImageView photoImageView = binding.photoImageView;
        */
        captureViewModel.currentTask.observe(getViewLifecycleOwner(), new Observer<Task>() {
            @Override
            public void onChanged(Task task) {
                binding.textBuilding.setText(task.getName());
            }
        });


        // Listener auf neue QR Codes
        qrCodeViewModel.getQrcodestring().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String s) {
                Log.d("CaptureFragment", qrCodeViewModel.getQrcodestring().getValue());
                captureViewModel.currentNode().getValue().setQrURL(s);
                captureViewModel.updateNodeQrCode(s);
                spinnerSelectWaypoint.setSelection(qrCodeViewModel.getObjPosition());
            }
        });


        // OnClickListener to open the camera for Photos
        imageAddPicture.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v) {
                captureViewModel.updateNodeDescription(String.valueOf(textInputDescription.getText()));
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

        // ArrayAdapter for spinnerSelectWaypoint
        ArrayAdapter<String> selectWaypointAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, new ArrayList<>());
        selectWaypointAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSelectWaypoint.setAdapter(selectWaypointAdapter);



        // Restore Spinner positions
        if (savedInstanceState != null) {
            spinnerWaypointPosition = savedInstanceState.getInt("spinnerSelectWaypointPosition", -1);
        }

        // Set Spinner selections based on the restored positions
        if (spinnerWaypointPosition != -1) {
            spinnerSelectWaypoint.setSelection(spinnerWaypointPosition);
        }




        spinnerPointType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectItemView, int position, long id) {
                String selectedItem = parentView.getItemAtPosition(position).toString();

                if ("Wartungsobjekt".equals(selectedItem)) {
                    //binding.textInputDescription.setText(null);
                   // binding.textInputObjName.setText(null);
                    //needs to be changed once I figure out how to deal with images
                    // binding.textAddPicture.setText("Photo has been set" + node.getImage());
                    cardViewQrCode.setVisibility(View.VISIBLE);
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
                            qrCodeViewModel.setObjPosition(spinnerSelectWaypoint.getSelectedItemPosition());
                        }
                        public void onNothingSelected(AdapterView<?> adapterView){

                        }
                    });
                    captureViewModel.currentNode().observe(getViewLifecycleOwner(), new Observer<Node>() {
                        @Override
                        public void onChanged(Node node) {
                            if (node != null){
                            if(node.getMaintenanceObject()){
                                spinnerPointType.setSelection(positionMaintenanceObj);
                                binding.textInputDescription.setText(node.getDescription());
                                binding.textInputObjName.setText(node.getName());
                                //needs to be changed once I figure out how to deal with images
                                // binding.textAddPicture.setText("Photo has been set" + node.getImage());
                                if (captureViewModel.currentNode().getValue() != null) {

                                /*  qrBundle = new Bundle();
                                    qrBundle.putLong("nodeId", captureViewModel.currentNode().getValue().getId());
                                    qrBundle.putString("QrURL", captureViewModel.currentNode().getValue().getQrURL());
                                    qrBundle.putInt("SpinnerPos",spinnerSelectWaypoint.getSelectedItemPosition());
                                    Log.d("SpinnerPosition", String.valueOf(spinnerWaypointPosition));
                                    Log.d("SpinnerPosition", "Spinnervalue"+String.valueOf(spinnerSelectWaypoint.getSelectedItemPosition()));
                                    Log.d("BundleContent","the bundle content is"+ qrBundle.getString("QrUrl")+qrBundle.getLong("nodeId")+qrBundle.getInt("SpinnerPos"));
                                }  else {
                                    qrBundle = null;
                                   }
                                modifiedQrBundle = getArguments();
                                if (modifiedQrBundle != null){
                                    Bundle modifiedBundle = modifiedQrBundle.getBundle("modifiedBundle");
                                    if(modifiedQrBundle.getLong("nodeId") == qrBundle.getLong("nodeId")){
                                        spinnerSelectWaypoint.setSelection(modifiedBundle.getInt("SpinnerPos"));
                                        Log.d("modifiedBundleQrURL",(modifiedQrBundle.getString("QrURL")));
                                        captureViewModel.updateNodeQrCode((modifiedQrBundle.getString("QrURL")));
                                        binding.textQrScanned.setText(captureViewModel.currentNode().getValue().getQrURL());
                                        Log.d("currentNodeURl",captureViewModel.currentNode().getValue().getQrURL());
                                        textAddQr.setVisibility(View.GONE);
                                        textQrScanned.setVisibility(View.VISIBLE);
                                    }*/
                                }

                            }
                        }
                        }
                    });
                    // OnClickListener to open the camera for Qr-Code
                    imageAddQrButton.setOnClickListener(new View.OnClickListener(){
                        public void onClick(View v){
                            // QrURL can be null at this point

                            captureViewModel.updateNodeDescription(String.valueOf(textInputDescription.getText()));
                            Log.d("textInputDesc", "Text Changed" + String.valueOf(textInputDescription.getText()));

                            Navigation.findNavController(v).navigate(R.id.action_navigation_capture_to_qrCodeFragment, qrBundle);
                        }
                    });
                } else if ("Weg".equals(selectedItem)) {
                    binding.textInputDescription.setText(null);
                    binding.textInputObjName.setText(null);
                    cardViewQrCode.setVisibility(View.GONE);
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

        //spinnerSelectWaypoint.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
        //    @Override
        //    public void onItemSelected(AdapterView<?> parentView, View selectItemView, int position, long id) {
        //        String selectedItem = parentView.getItemAtPosition(position).toString();
        //        captureViewModel.onSpinnerItemSelected(R.id.spinner_select_waypoint, selectedItem);
        //    }
//
        //    @Override
        //    public void onNothingSelected(AdapterView<?> adapterView) {
//
        //    }
        //});

        return binding.getRoot();
    }

    // Custom method to set QR code data
    public void setQrCodeData(String qrCodeData) {

        // For example, you can update a TextView with the QR code data
        TextView qrCodeTextView = binding.textAddQr;
        qrCodeTextView.setText(qrCodeData);
    }
    @Override
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);

        // Save variables to the bundle
        outState.putInt("spinnerPointTypePosition", spinnerPointType.getSelectedItemPosition());
        outState.putInt("spinnerSelectWaypointPosition", spinnerSelectWaypoint.getSelectedItemPosition());
    }
    @Override
    public void onViewStateRestored(@Nullable Bundle savedInstanceState) {
        super.onViewStateRestored(savedInstanceState);
        if (savedInstanceState != null) {
            spinnerWaypointPosition = savedInstanceState.getInt("spinnerSelectWaypointPosition", -1);
            spinnerPointTypePosition = savedInstanceState.getInt("spinnerPointTypePosition", -1);
        }
    }
}
