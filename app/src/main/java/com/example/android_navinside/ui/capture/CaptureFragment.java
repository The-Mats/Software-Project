package com.example.android_navinside.ui.capture;


import android.graphics.Color;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;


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
import androidx.navigation.fragment.NavHostFragment;

import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;

import com.example.android_navinside.model.Edge;
import com.example.android_navinside.model.Node;
import com.example.android_navinside.R;
import com.example.android_navinside.databinding.FragmentCaptureBinding;
import com.example.android_navinside.model.Task;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class CaptureFragment extends Fragment {
    //@todo change title from address to address of the job
    public Spinner spinnerPointType ;
    public Spinner spinnerSelectWaypoint;
    private ImageButton imageAddQrButton;
    private ImageButton imageAddPicture;
    private  Button addPointButton;
    private Button buttonDeleteObj;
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

    private List<String> itemObjNamesLowerSpinner;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, Bundle savedInstanceState) {
        Log.d("onCreateView", "onCreateView aufgerufen" );
        captureViewModel = new ViewModelProvider(this).get(CaptureViewModel.class);
        qrCodeViewModel = new ViewModelProvider(this).get(QrCodeViewModel.class);

        Log.d("onCreateView", "" + captureViewModel);

        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_capture, container, false);
        if(captureViewModel.getImage()!= null){
        Log.d("CaptureViewModel", Arrays.toString(captureViewModel.getImage()));

            Log.d("CaptureViewModel",Byte.toString(captureViewModel.getImage()[3]) );
        }

        // TODO muss eig getArguments
        Bundle bundle = getArguments();
        Log.d("Capture", "This is the JobId that was given: " + bundle.getLong("jobId"));

        NavController navController = NavHostFragment.findNavController(this);

        //---------------SPListener-auf-QR-und-Pic--------------------------------------------------

        MutableLiveData<String> liveDataQr = navController.getCurrentBackStackEntry()
                .getSavedStateHandle()
                .getLiveData("qrcode");
        liveDataQr.observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String s) {
                Log.d("CaptureFragmentQRgetet", s);
                navController.getCurrentBackStackEntry()
                        .getSavedStateHandle();
                captureViewModel.updateNodeQrCode(s);
                Log.d("CaptureFragmentTest1", "the currentNodeQr is: " + captureViewModel.currentNode().getValue().getQrURL());
                //if( qrCodeViewModel.getObjPosition() != -1) {
                //    spinnerSelectWaypoint.setSelection(qrCodeViewModel.getObjPosition());
                //    Log.d("CaptureFragmentTest1", "the currentSpinnerSelectedItemId is: " + qrCodeViewModel.getObjPosition());
                //}
                captureViewModel.setSpinnerPositionNeedsChange(true);
                Log.d("awdda","" + qrCodeViewModel.getObjPosition());
                //spinnerSelectWaypoint.setSelection(qrCodeViewModel.getObjPosition());
            }
        });

        MutableLiveData<byte[]> liveDataPic = navController.getCurrentBackStackEntry()
                .getSavedStateHandle()
                .getLiveData("image");
        liveDataPic.observe(getViewLifecycleOwner(), new Observer<byte[]>() {
            @Override
            public void onChanged(byte[] image) {
                Log.d("CaptureFragmentImage getet", "Received image data: " + Arrays.toString(image));
                Log.d("CaptureFragmentImage getet", "Type of image: " + image.getClass().getName());
                navController.getCurrentBackStackEntry()
                        .getSavedStateHandle();
                captureViewModel.updateNodeImage(image);


                Log.d("CaptureFragmentImage getet","array ist " + captureViewModel.getImage());
                captureViewModel.setSpinnerPositionNeedsChange(true);
            }
        });


        //---------------Binding--------------------------------------------------------------------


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
        buttonDeleteObj = binding.buttonDeleteObj;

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

        //bundle.putLong("JobID", 1L);

        if (captureViewModel.currentTask.getValue() != null) {
            if (bundle.getLong("jobId") != captureViewModel.currentTask.getValue().getId()) {
                captureViewModel.loadJobFromDb();
            }
        } else {
            captureViewModel.setJobId(bundle.getLong("jobId"));
            captureViewModel.setTaskId(bundle.getLong("taskId"));
            captureViewModel.loadJobFromDb();

        }

        captureViewModel.currentTask.observe(getViewLifecycleOwner(), new Observer<Task>() {
            @Override
            public void onChanged(Task task) {
                binding.textBuilding.setText(task.getName());
                captureViewModel.setTaskId(task.getId());
            }
        });

        // Listener auf neue QR Codes
        qrCodeViewModel.getQrcodestring().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String s) {
                captureViewModel.currentNode().getValue().setQrURL(s);

            }
        });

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



        spinnerPointType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectItemView, int position, long id) {
                String selectedItem = parentView.getItemAtPosition(position).toString();
                fillLowerSpinner();

                if(captureViewModel.getSpinnerPositionNeedsChange()) {
                    if (qrCodeViewModel.getObjPosition() != -1) {
                        int selectedPosition = spinnerSelectWaypoint.getSelectedItemPosition();
                        if (qrCodeViewModel.getObjPosition() != selectedPosition) {
                            spinnerSelectWaypoint.setSelection(qrCodeViewModel.getObjPosition());
                            captureViewModel.setSpinnerPositionNeedsChange(false);
                            Log.d("SpinnerPosition", String.valueOf(captureViewModel.getSpinnerPositionNeedsChange()));
                        }
                    }
                }


                if ("Wartungsobjekt".equals(selectedItem)) {

                    cardViewQrCode.setVisibility(View.VISIBLE);
                    textInputObjName.setEnabled(false);
                    addPointButton.setEnabled(true);
                    buttonDeleteObj.setVisibility(View.GONE);

                    selectWaypointAdapter.clear();
                    selectWaypointAdapter.addAll(itemObjNamesLowerSpinner);
                    selectWaypointAdapter.notifyDataSetChanged();

                } else if ("Weg".equals(selectedItem)) {
                    binding.textInputDescription.setText(null);
                    binding.textInputObjName.setText(null);
                    cardViewQrCode.setVisibility(View.GONE);
                    textInputObjName.setEnabled(true);
                    addPointButton.setEnabled(true);
                    buttonDeleteObj.setVisibility(View.GONE);

                    selectWaypointAdapter.clear();
                    selectWaypointAdapter.addAll(itemObjNamesLowerSpinner);
                    selectWaypointAdapter.notifyDataSetChanged();

                } else if("Wegpunkt".equals(selectedItem)) {
                    binding.textInputDescription.setText(null);
                    binding.textInputObjName.setText(null);
                    cardViewQrCode.setVisibility(View.GONE);
                    textInputObjName.setEnabled(true);
                    addPointButton.setEnabled(true);
                    buttonDeleteObj.setVisibility(View.VISIBLE);
                    buttonDeleteObj.setEnabled(true);

                    selectWaypointAdapter.clear();
                    selectWaypointAdapter.addAll(itemObjNamesLowerSpinner);
                    for(int i=0 ; i<selectWaypointAdapter.getCount() ; i++){
                        Object obj = selectWaypointAdapter.getItem(i);
                        Log.d("selectWaypointAdapter", (String) obj);
                    }

                    selectWaypointAdapter.notifyDataSetChanged();
                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        spinnerSelectWaypoint.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener(){
            public void onItemSelected(AdapterView<?> parentView, View selectItemView, int position, long id) {

                String selectedItemWaypoint = parentView.getItemAtPosition(position).toString();
                if ("<Neues Wartungsobjekt hinzufügen>".equals(selectedItemWaypoint)) {
                    Log.d("Wartungsobjekt hinzufügen", "WOB hinzugefügt");
                     textInputObjName.setEnabled(true);
                     textInputObjName.setText("");
                     textInputDescription.setText("");
                     addPointButton.setText("OBJEKT HINZUFÜGEN");
                }else if("<Neuen Wegpunkt hinzufügen>".equals(selectedItemWaypoint)){
                    Log.d("Wegpunkt hinzufügen","WGP hinzugefügt");
                    addPointButton.setText("OBJEKT HINZUFÜGEN");
                } else {
                    addPointButton.setText("OBJEKT BEARBEITEN");
                }

                    //    captureViewModel.setCurrentNode(captureViewModel.maintenanceObjItems.getValue().get(position));
                if(spinnerPointType.getSelectedItem().equals("Wegpunkt") && !(selectedItemWaypoint.equals("<Neuen Wegpunkt hinzufügen>"))){
                    captureViewModel.setCurrentNode(captureViewModel.waypointItems.getValue().get(position));
                    Log.d("Wartungsobjekt hinzufügen",selectedItemWaypoint + spinnerPointType.getSelectedItem() + spinnerSelectWaypoint.getSelectedItemPosition());
                }
                else if(spinnerPointType.getSelectedItem().equals("Wartungsobjekt") && !(selectedItemWaypoint.equals("<Neues Wartungsobjekt hinzufügen>"))){
                    textInputObjName.setEnabled(false);
                    captureViewModel.setCurrentNode(captureViewModel.maintenanceObjItems.getValue().get(position));
                    Log.d("Wartungsobjekt hinzufügen", String.valueOf(captureViewModel.maintenanceObjItems.getValue().get(position)));
                    Log.d("Wartungsobjekt hinzufügen",selectedItemWaypoint + spinnerPointType.getSelectedItem() + spinnerSelectWaypoint.getSelectedItemPosition());
                }
                else if(spinnerPointType.getSelectedItem().equals("Weg")){
                    captureViewModel.setCurrentEdge(captureViewModel.edgeItems.getValue().get(position));
                    Log.d("Wartungsobjekt hinzufügen", String.valueOf(captureViewModel.edgeItems.getValue().get(position)));
                }

            }

            public void onNothingSelected(AdapterView<?> adapterView){

            }
        });
                // OnClickListener to open the camera for Photos
        imageAddPicture.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                qrCodeViewModel.setObjPosition(spinnerSelectWaypoint.getSelectedItemPosition());
               captureViewModel.updateNodeDescription(String.valueOf(textInputDescription.getText()));
               Log.d("textInputDesc", "Text Changed" + String.valueOf(textInputDescription.getText()));
               Navigation.findNavController(v).navigate(R.id.action_navigation_capture_to_navigation_camera);
            }
        });

        addPointButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //captureViewModel.updateNodeDescription(String.valueOf(textInputDescription.getText()));
                Log.d("CaptureFragment", "Add button gedrückt");
                String selectedItemLowerSpinner = spinnerSelectWaypoint.getSelectedItem().toString();
                switch(spinnerPointType.getSelectedItemPosition()) {

                    case -1:
                        // no spinner item is selected
                        Log.e("spinnerPointTypeSelectedItem","No Object is selected");
                        break;

                    case 0:
                        if("<Neuen Wegpunkt hinzufügen>".equals(selectedItemLowerSpinner)) {
                            captureViewModel.createNewWaypoint(String.valueOf(textInputObjName.getText()), String.valueOf(textInputDescription.getText()), null);
                        } else {
                            captureViewModel.updateNodeDescription(String.valueOf(textInputDescription.getText()));
                            captureViewModel.updateNodeName(String.valueOf(textInputObjName.getText()));
                        }
                        break;

                    case 1:
                        captureViewModel.updateNodeDescription(String.valueOf(textInputDescription.getText()));
                        Log.d("CapFrag", "Wartungsobjekt hinzugefügt (sollte ein wartungsobjekt zur route hinzufügen");
                        break;

                    case 2:
                        captureViewModel.updateEdgeDescription(String.valueOf(textInputDescription.getText()));
                        Log.d("CapFrag", "Edge geändert (sollte nur die beschreibung und das bild einer bestehenden edge änden)");
                        break;

                    default:
                        Log.e("CapFrag", "Addbutton konnte keine obere Spinnerposition finden");
                        break;

                }
            }
        });

        buttonDeleteObj.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                 captureViewModel.deleteCurrentNode();
                 fillLowerSpinner();
            }

        });

        // OnClickListener to open the camera for Qr-Code
        imageAddQrButton.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v){
                qrCodeViewModel.setObjPosition(spinnerSelectWaypoint.getSelectedItemPosition());
                captureViewModel.updateNodeDescription(String.valueOf(textInputDescription.getText()));
                Navigation.findNavController(v).navigate(R.id.action_navigation_capture_to_qrCodeFragment);

            }
        });

        captureViewModel.currentNode().observe(getViewLifecycleOwner(), new Observer<Node>() {
            @Override
            public void onChanged(Node node) {
                if (node != null) {
                    if (node.getMaintenanceObject()) {
                        //spinnerPointType.setSelection(positionMaintenanceObj);
                        binding.textInputDescription.setText(node.getDescription());
                        binding.textInputObjName.setText(node.getName());           // binding.textAddPicture.setText("Photo has been set" + node.getImage());
                        if (captureViewModel.currentNode().getValue() != null) {


                        }
                    }
                }
            }
        });

        captureViewModel.getNewNodeId().observe(getViewLifecycleOwner(), new Observer<Long>() {
            @Override
            public void onChanged(Long aLong) {
                captureViewModel.createNewEdge();
            }
        });


        return binding.getRoot();
    }

    private void fillLowerSpinner() {
        List<String> itemObjNames = new ArrayList<>();
        itemObjNamesLowerSpinner = itemObjNames;

        switch(spinnerPointType.getSelectedItemPosition()) {
            case -1:
                // no spinner item is selected
                Log.e("spinnerPointTypeSelectedItem","No Object is selected");
                break;
            case 0:

                if(captureViewModel.waypointItems.getValue()!=null){
                    Log.d("spinnerPointTypeSelectedItem","Waypoint is selected");
                    for(Node node : captureViewModel.waypointItems.getValue()){
                        itemObjNames.add(node.getName() + " " + node.getId());
                    }
                    itemObjNames.add("<Neuen Wegpunkt hinzufügen>");
                    Log.d("spinnerPointTypeSelectedItem", itemObjNames.toString());
                }

                break;
            case 1:

                if(captureViewModel.waypointItems.getValue()!=null){
                Log.d("spinnerPointTypeSelectedItem","MaintenanceObj is selected");
                    for(Node node : captureViewModel.maintenanceObjItems.getValue()){
                        itemObjNames.add(node.getName() + " " + node.getId());
                    }
                    itemObjNames.add("<Neues Wartungsobjekt hinzufügen>");
                    Log.d("spinnerPointTypeSelectedItem", captureViewModel.maintenanceObjItems.getValue().toString());
                    Log.d("spinnerPointTypeSelectedItem", itemObjNames.toString());
                }
                break;

            case 2:
                if(captureViewModel.waypointItems.getValue()!=null) {
                    Log.d("spinnerPointTypeSelectedItem", "Edge is selected");
                    for (Edge edge : captureViewModel.edgeItems.getValue()) {
                        itemObjNames.add("" + edge.getId());
                    }
                }
                break;
            default:
                Log.e("CapFrag", "Unterer Spinner konnte keine Liste laden");
                break;
        }
    }
}
