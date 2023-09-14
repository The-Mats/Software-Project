package com.example.android_navinside.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;


import java.util.ArrayList;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.android_navinside.model.Job;
import com.example.android_navinside.R;
import com.example.android_navinside.databinding.FragmentHomeBinding;
import com.example.android_navinside.model.JobDao;
import com.example.android_navinside.persistence.MobileDatabase;
import dagger.hilt.android.AndroidEntryPoint;


@AndroidEntryPoint
public class HomeFragment extends Fragment implements HomeAdapter.ListItemClickListener{
    //https://developer.android.com/topic/libraries/view-binding

    /*
    @ Inject
      MobileDatabase;
     */
    private FragmentHomeBinding binding;


    private HomeAdapter homeAdapter;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        HomeViewModel homeViewModel = new HomeViewModel(this).get(HomeViewModel.class);
        binding = FragmentHomeBinding.inflate(inflater,container,false);
        View root = binding.getRoot();


        RecyclerView recyclerView = binding.homeRecyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(root.getContext()));
        recyclerView.setHasFixedSize(true);

        HomeAdapter adapter = new HomeAdapter(this);
        recyclerView.setAdapter(homeAdapter);

        binding.setUsername("Test");

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
    @Override
    public void onListItemClick(int position) {
        // do nothing
    }
}
