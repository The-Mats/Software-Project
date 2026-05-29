package com.example.android_navinside.ui.navigation;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.android_navinside.R;
import com.example.android_navinside.databinding.FragmentCurrentstepBinding;
import com.example.android_navinside.databinding.FragmentNavigationBinding;

public class NavigationFragment extends Fragment {

    private NavigationViewModel navigationViewModel;
    private FragmentNavigationBinding binding;

    public static NavigationFragment newInstance() {
        return new NavigationFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentNavigationBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        navigationViewModel = new ViewModelProvider(getActivity()).get(NavigationViewModel.class);
        return root;

    }
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
    }

}