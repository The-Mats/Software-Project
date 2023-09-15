package com.example.android_navinside.ui.navigation;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.example.android_navinside.R;
import com.example.android_navinside.databinding.FragmentCurrentstepBinding;
import com.example.android_navinside.databinding.FragmentEdgeBinding;
import com.example.android_navinside.databinding.FragmentMaintenanceobjectBinding;
import com.example.android_navinside.databinding.FragmentNavigationBinding;
import com.example.android_navinside.databinding.FragmentWaypointBinding;
import com.example.android_navinside.databinding.NavigationAppBinding;

import java.util.zip.Inflater;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class CurrentStepFragment extends Fragment{

    private FragmentCurrentstepBinding binding;
    private NavigationViewModel navigationViewModel;



    //public static NavigationFragment newInstance() {
    //    return new NavigationFragment();
    //}

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        binding = FragmentCurrentstepBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        navigationViewModel = new ViewModelProvider(getActivity()).get(NavigationViewModel.class);

        //navigationViewModel.setStartStep();


        return root;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        buildMaintenanceObjectView();

        Log.d("CurrentStepFragment", "Ich wurde kreiert");




        // TODO Button Logik implementieren

        //TODO Spinner mit Nodes?

        //-----------------Waypoint-----------------------------------------------------------------

        binding.waypointView.ButtonNextw.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                navigationViewModel.nextStep();
                Log.d("CurrentStepFragment", "buttonnextw");
                buildEdgeView();
            }
        });

        binding.waypointView.ButtonPreviousw.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                navigationViewModel.previousStep();
                Log.d("CurrentStepFragment", "buttonprevw");
                buildMaintenanceObjectView();
            }
        });

        binding.waypointView.buttonEditWaypoint.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //TODO Button Bearbeiten ?
            }
        });

        //-----------------MaintenanceObject--------------------------------------------------------

        binding.maintenanceObjectView.buttonConfirmMaintenance.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });

        binding.maintenanceObjectView.buttonScanQrCode.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });

        binding.maintenanceObjectView.ButtonNextm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.d("CurrentStepFragment", "buttonnextm");
                //navigationViewModel.nextStep();
                buildEdgeView();
            }
        });

        binding.maintenanceObjectView.ButtonPreviousm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.d("CurrentStepFragment", "buttonprevm");
                //navigationViewModel.nextStep();
                buildWaypointView();

            }
        });

        binding.maintenanceObjectView.buttonEditMaintenanceobject.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //TODO Button Bearbeiten ?
            }
        });

        //-----------------Edge---------------------------------------------------------------------

        binding.edgeView.ButtonNexte.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //navigationViewModel.nextStep();
                Log.d("CurrentStepFragment", "buttonnexte");
                //navigationViewModel.nextStep();
                buildMaintenanceObjectView();
            }
        });

        binding.edgeView.ButtonPreviouse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //navigationViewModel.previousStep();
                Log.d("CurrentStepFragment", "buttonpreve");
                buildWaypointView();

            }
        });

        binding.edgeView.buttonEditEdge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //TODO Button Bearbeiten ?
            }
        });


        //Ändert sich der Standpunkt auf der Route, wird das Fragment umgebaut

        navigationViewModel.getCurrentStep().observe(getViewLifecycleOwner(), new Observer<Long>() {
            @Override
            public void onChanged(@Nullable Long currentStepId) {
                if (currentStepId == null) {
                    return;
                }
                switch(navigationViewModel.getCurrentType()) {
                    case "Waypoint" :
                        buildWaypointView();
                        break;

                    case "Maintenance" :
                        buildMaintenanceObjectView();
                        break;

                    case "Edge" :
                        buildEdgeView();
                        break;

                    default:
                        break;
                }
            }
        });
    }

    private void buildWaypointView() {
        binding.maintenanceObjectView.getRoot().setVisibility(View.GONE);
        binding.maintenanceObjectView.getRoot().setEnabled(false);
        binding.edgeView.getRoot().setVisibility(View.GONE);
        binding.edgeView.getRoot().setEnabled(false);
        binding.waypointView.getRoot().setVisibility(View.VISIBLE);
        binding.waypointView.getRoot().setEnabled(true);

    }

    private void buildMaintenanceObjectView() {
        Log.d("CurrentStepFragment", "buildmain");
        binding.waypointView.getRoot().setVisibility(View.GONE);
        binding.waypointView.getRoot().setEnabled(false);
        binding.edgeView.getRoot().setVisibility(View.GONE);
        binding.edgeView.getRoot().setEnabled(false);
        binding.maintenanceObjectView.getRoot().setVisibility(View.VISIBLE);
        binding.maintenanceObjectView.getRoot().setEnabled(true);


        //mainObView.descriptionMaintenanceobject.setText(navigationViewModel.getDescription());
        //mainObView.pictureMaintenanceobject.setImageBitmap(navigationViewModel.getPicture());
        //// TODO Name der id im binding ist etwas irreführend
        //mainObView.nameOfJob.setText(navigationViewModel.getName());

        // TODO Datum speichern im Joblog
    }

    private void buildEdgeView(){
        binding.maintenanceObjectView.getRoot().setVisibility(View.GONE);
        binding.maintenanceObjectView.getRoot().setEnabled(false);
        binding.waypointView.getRoot().setVisibility(View.GONE);
        binding.waypointView.getRoot().setEnabled(false);
        binding.edgeView.getRoot().setVisibility(View.VISIBLE);
        binding.edgeView.getRoot().setEnabled(true);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }


/*    public void buttonClicked(View view) {
        R.id.Button_nextw
        switch (view.getId()) {
            case R.id.Butto
        }
    }*/
/*    @Override
    public void onClick(View v) {

        final int vId = v.getId();

        switch (vId) {

            case R.id.Button_nextw:

                break;

            default:
                break;
        }


    }*/

}
