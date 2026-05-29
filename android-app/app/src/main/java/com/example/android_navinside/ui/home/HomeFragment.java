package com.example.android_navinside.ui.home;

import android.content.res.AssetManager;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.android_navinside.R;
import com.example.android_navinside.databinding.FragmentHomeBinding;
import com.example.android_navinside.network.interaction.JobWrapper;
import com.example.android_navinside.network.interaction.SpringDateAdapter;
import com.example.android_navinside.network.job.JobRepository;
import com.example.android_navinside.ui.login.data.model.LoggedInUser;
import com.example.android_navinside.ui.login.data.model.LoggedInUserManager;
import com.example.android_navinside.ui.setting.UserData;
import com.example.android_navinside.ui.setting.UserData;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import dagger.hilt.android.AndroidEntryPoint;


@AndroidEntryPoint
public class HomeFragment extends Fragment implements HomeAdapter.ListItemClickListener{


    private FragmentHomeBinding binding;
    private HomeAdapter homeAdapter;
    private HomeViewModel homeViewModel;
    private UserData userData;
    private LoggedInUserManager loggedInUserManager;
    private LoggedInUser loggedInUser;
    private NavController navController;


    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {


        binding = FragmentHomeBinding.inflate(inflater, container, false);
        View root = binding.getRoot();


        homeViewModel = new ViewModelProvider(getActivity()).get(HomeViewModel.class);
        homeAdapter = new HomeAdapter(this);

        RecyclerView recyclerView = binding.homeRecyclerView;
        recyclerView.setAdapter(homeAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        NavHostFragment navHostFragment =
                (NavHostFragment) requireActivity().getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment_activity_main);
        assert navHostFragment != null;
        this.navController = navHostFragment.getNavController();
        return root;
    }
   public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
       super.onViewCreated(view, savedInstanceState);
       //Willkommenstext zu Usernamen ändern
       if (homeViewModel.getName() != null) {
           TextView tview = view.findViewById(R.id.welcome_text);
           tview.setText(homeViewModel.getName());
       }
       ImageButton syncbutton = view.findViewById(R.id.synchronisation_button);

       TextView userName = view.findViewById(R.id.welcome_text);
       //userName.setText("Hallo " + loggedInUserManager.getName());

       syncbutton.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               homeViewModel.getSyncJobs().syncOnClick();

           }
       });

       homeViewModel.getJobWrapperList().observe(getViewLifecycleOwner(), new Observer<List<JobWrapper>>() {

           @Override
           public void onChanged(List<JobWrapper> jobWrappers) {
               if(jobWrappers.size() != 0) {
                   homeViewModel.createJobData();
                   //Log.d("HomeFragOnViewCreated", jobDataList.get(0).getName().toString());

                   homeViewModel.getJobDataList().observe(getViewLifecycleOwner(), jobData -> homeAdapter.setJobList(jobData));

               } else {

               }
           }
       });

       homeViewModel.getSyncJobs().getWrapped().observe(getViewLifecycleOwner(), new Observer<Boolean>() {
           @Override
           public void onChanged(Boolean aBoolean) {
               homeViewModel.getSyncJobs().sendJobs();
           }
       });
       homeViewModel.getSyncJobs().getWrapperListLive().observe(getViewLifecycleOwner(), new Observer<List<JobWrapper>>() {
           @Override
           public void onChanged(List<JobWrapper> jobWrappers) {
               homeViewModel.setJobWrapperList(jobWrappers);
           }
       });
       
       homeViewModel.getSyncJobs().getSent().observe(getViewLifecycleOwner(), new Observer<Boolean>() {
           @Override
           public void onChanged(Boolean aBoolean) {
               if(aBoolean) {
                   Toast.makeText(
                           getContext().getApplicationContext(),
                           "successfully synced",
                           Toast.LENGTH_LONG).show();
               }else{
                   Toast.makeText(
                           getContext().getApplicationContext(),
                           "failed to sync",
                           Toast.LENGTH_LONG).show();
               }
           }
       });


   }
   @Override
   public void onDestroyView () {
       super.onDestroyView();
       binding = null;
   }
   @Override
   public void onListItemClick ( int position){
        homeViewModel.setCurrentJobData(homeAdapter.getJobById(position));
                Log.d("JobDataTest", homeAdapter.getJobById(position).getName());
        this.navController.navigate((R.id.action_navigation_home_to_auftragsuebersicht));
   }

}
