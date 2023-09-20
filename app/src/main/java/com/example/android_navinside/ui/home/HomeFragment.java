package com.example.android_navinside.ui.home;

import android.content.res.AssetManager;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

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
import com.example.android_navinside.ui.setting.UserData;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;

import org.w3c.dom.Text;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import dagger.hilt.android.AndroidEntryPoint;


@AndroidEntryPoint
public class HomeFragment extends Fragment implements HomeAdapter.ListItemClickListener{
    //https://developer.android.com/topic/libraries/view-binding


    ArrayList<JobWrapper> jobList = new ArrayList<>();


    private FragmentHomeBinding binding;

    private ImageButton captureButton;

    private JobRepository jobRepository;

    private HomeAdapter homeAdapter;
    private UserData userData;
    private HomeViewModel homeViewModel;
    private NavController navController;
    private JobWrapper jobWrapper;

    boolean dataisloaded = false;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {




            Moshi moshi = new Moshi.Builder().add(new SpringDateAdapter()).build();
            JsonAdapter<JobWrapper> jobWrapperAdapter = moshi.adapter(JobWrapper.class);
            AssetManager assetManager = getContext().getAssets();
            String json;
            try {
                InputStream inputStream = assetManager.open("bspJson.json");
                int size = inputStream.available();
                byte[] buffer = new byte[size];
                inputStream.read(buffer);
                json = new String(buffer, "UTF-8");
                this.jobWrapper = jobWrapperAdapter.fromJson(json);

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        if(!dataisloaded) {
            jobList.add(this.jobWrapper);
            dataisloaded = true;
        }



        binding = FragmentHomeBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        //assert getArguments() != null;
        homeViewModel = new ViewModelProvider(getActivity()).get(HomeViewModel.class);




        Log.d("HomeFrag", jobList.get(0).getTask().getName());
        //homeViewModel.setJobWrapperList((List<JobWrapper>) getArguments().get("jobs"));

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

       // TODO: Set the username to welcome_text
       TextView userName = view.findViewById(R.id.welcome_text);
       //userName.setText("Hallo " + userData.getName());
       ImageButton syncbutton = view.findViewById(R.id.synchronisation_button);
       syncbutton.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               // Handle the click event here
               // You can access the position of the clicked item via the 'position' variable
               homeViewModel.setJobWrapperList(jobList);

           }
       });

       homeViewModel.getJobWrapperList().observe(getViewLifecycleOwner(), new Observer<List<JobWrapper>>() {

           @Override
           public void onChanged(List<JobWrapper> jobWrappers) {
               //captureButton = view.findViewById(R.id.submit_job_redirect_next_view);


               homeViewModel.createJobData();
               //Log.d("HomeFragOnViewCreated", jobDataList.get(0).getName().toString());

               homeViewModel.getJobDataList().observe(getViewLifecycleOwner(), jobData -> homeAdapter.setJobList(jobData));
               //homeAdapter.setJobList(jobDataList);


           }
       });

       //Testing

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
