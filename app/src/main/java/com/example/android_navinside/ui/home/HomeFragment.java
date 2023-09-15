package com.example.android_navinside.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.android_navinside.R;
import com.example.android_navinside.databinding.ActivityMainBinding;
import com.example.android_navinside.databinding.FragmentHomeBinding;
import com.example.android_navinside.model.JobDao;
import com.example.android_navinside.persistence.MobileDatabase;

import java.util.ArrayList;

import dagger.hilt.android.AndroidEntryPoint;


@AndroidEntryPoint
public class HomeFragment extends Fragment implements ListItemClickListener{
    //https://developer.android.com/topic/libraries/view-binding



    ArrayList<Usertestmodel> usertestmodels = new ArrayList<>();

    private FragmentHomeBinding binding;

    private ImageButton captureButton;

    private HomeAdapter homeAdapter;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

       // super.onCreate(savedInstanceState);

        binding = FragmentHomeBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        captureButton = root.findViewById(R.id.submit_job_redirect_next_view);

        RecyclerView recyclerView = binding.homeRecyclerView;

        setUpUserModel();

        HomeAdapter adapter = new HomeAdapter(root.getContext(), usertestmodels, this);

        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(root.getContext()));

/*
        captureButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Navigation.findNavController(view).navigate(R.id.action_navigation_home_to_auftragsuebersicht);
            }


            // Navigate to CaptureFragment when the button is clicked
   //         NavController navController = Navigation.findNavController(requireActivity(), R.id.nav_host_fragment_activity_main);
     //       navController.navigate(R.id.action_navigation_home_to_auftragsuebersicht);
        });*/
       // final TextView textView = binding.textHome;
       // homeViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    private void setUpUserModel () {
        String [] usernames = getResources().getStringArray(R.array.testusertxt);

        for (int i = 0; i<usernames.length; i++) {
            usertestmodels.add(new Usertestmodel(usernames[i]));

        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
    @Override
    public void onListItemClick(int position) {
        // NavController navController = Navigation.findNavController(requireActivity(), R.id.nav_host_fragment_activity_main);
        // navController.navigate(R.id.action_navigation_home_to_auftragsuebersicht);
    }


}
