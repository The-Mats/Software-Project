package com.example.android_navinside.ui.navigation;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import javax.inject.Inject;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.android_navinside.R;
import com.example.android_navinside.persistence.MobileDatabase;
import com.example.android_navinside.databinding.FragmentNavigationBinding;
public class NavigationFragment extends Fragment {
    @Inject
    MobileDatabase mobileDatabase;
    private NavigationViewModel mViewModel;
    private FragmentNavigationBinding binding;
    public static NavigationFragment newInstance() {
        return new NavigationFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        binding = FragmentNavigationBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        return inflater.inflate(R.layout.fragment_navigation, container, false);
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        mViewModel = new ViewModelProvider(this).get(NavigationViewModel.class);
        // TODO: Use the ViewModel
    }
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}