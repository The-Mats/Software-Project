package com.example.android_navinside.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.example.android_navinside.model.*;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.android_navinside.databinding.FragmentHomeBinding;
import com.example.android_navinside.model.JobDao;
import com.example.android_navinside.persistence.MobileDatabase;

public class HomeFragment extends Fragment {
    //https://developer.android.com/topic/libraries/view-binding

    /*
    @ Inject
      MobileDatabase;
     */
    private FragmentHomeBinding binding;



    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        HomeViewModel homeViewModel =
                new ViewModelProvider(this).get(HomeViewModel.class);

        binding = FragmentHomeBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        binding.textHome.setText(
                String.format("Willkommen %s, hier sind deine aktuellen Jobs:", User.getUser().getName())
        );
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    @Override
    public void onListItemClick(int position){
        //Bundle payload = new Bundle();

    }
}