package com.example.android_navinside.ui.navigation;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.android_navinside.databinding.FragmentCurrentstepBinding;
import com.example.android_navinside.databinding.FragmentEdgeBinding;
import com.example.android_navinside.databinding.FragmentMaintenanceobjectBinding;
import com.example.android_navinside.databinding.FragmentNavigationBinding;
import com.example.android_navinside.databinding.FragmentWaypointBinding;
import com.example.android_navinside.databinding.NavigationAppBinding;

import java.util.zip.Inflater;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class CurrentStepFragment extends Fragment {

    private FragmentCurrentstepBinding binding;
    private NavigationViewModel navigationViewModel;

    private FragmentMaintenanceobjectBinding mainObView;
    private FragmentWaypointBinding waypointView;
    private FragmentEdgeBinding edgeView;

    //public static NavigationFragment newInstance() {
    //    return new NavigationFragment();
    //}

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        binding = FragmentCurrentstepBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        navigationViewModel = new ViewModelProvider(getActivity()).get(NavigationViewModel.class);

        navigationViewModel.setStartStep();

        mainObView = binding.maintenanceObjectView;
        waypointView = binding.waypointView;
        edgeView = binding.edgeView;
        
        buildMaintenanceObjectView();

        return root;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Log.d("CurrentStepFragment", "Ich wurde kreiert");

        // TODO Button Logik implementieren

        //TODO Spinner mit Nodes?

        //-----------------Waypoint-----------------------------------------------------------------

        //TODO Button previous

        //TODO Button next

        //TODO Button Bearbeiten ?

        //-----------------MaintenanceObject--------------------------------------------------------

        //TODO Button Wartung durchgeführt

        //TODO QR-Button/identifizieren

        //TODO Button previous

        //TODO Button next

        //TODO Button Bearbeiten ?

        //-----------------Edge---------------------------------------------------------------------

        //TODO Button previous

        //TODO Button next

        //TODO Button Bearbeiten ?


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
        mainObView.getRoot().setVisibility(View.GONE);
        edgeView.getRoot().setVisibility(View.GONE);
        waypointView.getRoot().setVisibility(View.VISIBLE);

    }

    private void buildMaintenanceObjectView() {
        waypointView.getRoot().setVisibility(View.GONE);
        edgeView.getRoot().setVisibility(View.GONE);
        mainObView.getRoot().setVisibility(View.VISIBLE);


        mainObView.descriptionMaintenanceobject.setText(navigationViewModel.getDescription());
        mainObView.pictureMaintenanceobject.setImageBitmap(navigationViewModel.getPicture());
        // TODO Name der id im binding ist etwas irreführend
        mainObView.nameOfJob.setText(navigationViewModel.getName());

        // TODO Datum speichern im Joblog
    }

    private void buildEdgeView(){
        mainObView.getRoot().setVisibility(View.GONE);
        waypointView.getRoot().setVisibility(View.GONE);
        edgeView.getRoot().setVisibility(View.VISIBLE);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}
