package com.example.android_navinside.ui.navigation;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.example.android_navinside.R;
import com.example.android_navinside.databinding.FragmentCurrentstepBinding;

import com.example.android_navinside.model.Edge;
import com.example.android_navinside.model.Job;

import java.util.zip.Inflater;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class CurrentStepFragment extends Fragment{

    private FragmentCurrentstepBinding binding;
    private NavigationViewModel navigationViewModel;


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {



        binding = FragmentCurrentstepBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        navigationViewModel = new ViewModelProvider(getActivity()).get(NavigationViewModel.class);
        assert getArguments() != null;
        navigationViewModel.setJobId((Long) getArguments().get("jobId"));
        navigationViewModel.initCurrentStepWithJobId((Long) getArguments().get("jobId"));
        //navigationViewModel.initCurrentStepWithJobId(1l);
        return root;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        //--------------StateObserverCurrent--------------------------------------------------------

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

        //................ButtonNPObserver----------------------------------------------------------

        navigationViewModel.getNextEdge().observe(getViewLifecycleOwner(), new Observer<Edge>() {
            @Override
            public void onChanged(@Nullable Edge edge) {
                if (edge == null) {
                    binding.maintenanceObjectView.ButtonNextm.setEnabled(false);
                    binding.waypointView.ButtonNextw.setEnabled(false);
                } else {
                    binding.maintenanceObjectView.ButtonNextm.setEnabled(true);
                    binding.waypointView.ButtonNextw.setEnabled(true);
                }
            }
        });

        navigationViewModel.getPrevEdge().observe(getViewLifecycleOwner(), new Observer<Edge>() {
            @Override
            public void onChanged(@Nullable Edge edge) {
                if (edge == null) {
                    binding.maintenanceObjectView.ButtonPreviousm.setEnabled(false);
                    binding.waypointView.ButtonPreviousw.setEnabled(false);
                } else {
                    binding.maintenanceObjectView.ButtonPreviousm.setEnabled(true);
                    binding.waypointView.ButtonPreviousw.setEnabled(true);
                }
            }
        });


        // TODO Button Logik implementieren

        //TODO Spinner mit Nodes?

        //-----------------WaypointButtons----------------------------------------------------------

        binding.waypointView.ButtonNextw.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                navigationViewModel.nextStep();
            }
        });

        binding.waypointView.ButtonPreviousw.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                navigationViewModel.previousStep();
            }
        });

        binding.waypointView.buttonEditWaypoint.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //TODO Button Bearbeiten ?
            }
        });

        //-----------------MaintenanceObjectButtons-------------------------------------------------

        binding.maintenanceObjectView.buttonConfirmMaintenance.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                navigationViewModel.setMaintenanceObjectDate();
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
                navigationViewModel.nextStep();
            }
        });

        binding.maintenanceObjectView.ButtonPreviousm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                navigationViewModel.previousStep();
            }
        });

        binding.maintenanceObjectView.buttonEditMaintenanceobject.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //TODO Button Bearbeiten ?
            }
        });

        //-----------------EdgeButtons--------------------------------------------------------------

        binding.edgeView.ButtonNexte.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                navigationViewModel.nextStep();
            }
        });

        binding.edgeView.ButtonPreviouse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                navigationViewModel.previousStep();
            }
        });

        binding.edgeView.buttonEditEdge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //TODO Button Bearbeiten ?
            }
        });

    }

    private void buildWaypointView() {
        binding.maintenanceObjectView.getRoot().setVisibility(View.GONE);
        binding.maintenanceObjectView.getRoot().setEnabled(false);
        binding.edgeView.getRoot().setVisibility(View.GONE);
        binding.edgeView.getRoot().setEnabled(false);
        //build
        binding.waypointView.descriptionWaypoint.setText(navigationViewModel.getDescription());
        //binding.waypointView.pictureWaypoint.setImageBitmap(navigationViewModel.getPicture());
        //binding.waypointView.nameOfJob.setText(navigationViewModel.getTaskName());
        binding.waypointView.getRoot().setVisibility(View.VISIBLE);
        binding.waypointView.getRoot().setEnabled(true);

    }
    private void buildEdgeView() {
        binding.maintenanceObjectView.getRoot().setVisibility(View.GONE);
        binding.maintenanceObjectView.getRoot().setEnabled(false);
        binding.waypointView.getRoot().setVisibility(View.GONE);
        binding.waypointView.getRoot().setEnabled(false);
        //build
        binding.edgeView.descriptionEdge.setText(navigationViewModel.getDescription());
        //binding.edgeView.pictureEdge.setImageBitmap(navigationViewModel.getPicture());
        //binding.edgeView.nameOfJob.setText(navigationViewModel.getTaskName());
        binding.edgeView.getRoot().setVisibility(View.VISIBLE);
        binding.edgeView.getRoot().setEnabled(true);
    }
    private void buildMaintenanceObjectView() {
        Log.d("CurrentStepFragment", "buildmain");
        binding.waypointView.getRoot().setVisibility(View.GONE);
        binding.waypointView.getRoot().setEnabled(false);
        binding.edgeView.getRoot().setVisibility(View.GONE);
        binding.edgeView.getRoot().setEnabled(false);
        //build
        binding.maintenanceObjectView.descriptionMaintenanceobject.setText(navigationViewModel.getDescription());
        //binding.maintenanceObjectView.pictureMaintenanceobject.setImageBitmap(navigationViewModel.getPicture());
        //binding.maintenanceObjectView.nameOfJob.setText(navigationViewModel.getTaskName());
        binding.maintenanceObjectView.nameOfObject.setText(navigationViewModel.getName());
        binding.maintenanceObjectView.getRoot().setVisibility(View.VISIBLE);
        binding.maintenanceObjectView.getRoot().setEnabled(true);
    }
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}
