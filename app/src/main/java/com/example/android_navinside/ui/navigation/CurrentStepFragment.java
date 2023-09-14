package com.example.android_navinside.ui.navigation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.android_navinside.databinding.FragmentNavigationBinding;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class CurrentStepFragment extends Fragment {

    private FragmentNavigationBinding binding;
    private NavigationViewModel navigationViewModel;

    public static NavigationFragment newInstance() {
        return new NavigationFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentNavigationBinding.inflate(inflater, container, true);
        View root = binding.getRoot();

        navigationViewModel = new ViewModelProvider(getParentFragment()).get(NavigationViewModel.class);

        // TODO so sinnvoll?
        Long startId = navigationViewModel.getStartStep();
        navigationViewModel.setCurrentStep(startId);

        return root;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // TODO Button Logik implementieren

        navigationViewModel.getCurrentStep().observe(getViewLifecycleOwner(), new Observer<Long>() {
            @Override
            public void onChanged(@Nullable Long currentStepId) {
                if (currentStepId == null) {
                    return;
                }

                if (navigationViewModel.getNodeFlag()) {

                    if (navigationViewModel.currentIsWaypoint()) {
                        buildWaypointView();
                    } else {
                        buildMaintenanceObjectView();
                    }

                } else {
                    buildEdgeView();
                }
            }
        });
    }

    private void buildWaypointView() {
        binding.maintenanceObjectView.setVisible(false);
        binding.edgeView.setVisible(false);
        binding.waypointView.setVisible(true);
    }

    private void buildMaintenanceObjectView() {

    }

    private void buildEdgeView(){

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}
