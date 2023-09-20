package com.example.android_navinside.ui.home;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.Button;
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
import com.example.android_navinside.databinding.AuftragsUebersichtBinding;
import com.example.android_navinside.R;
import com.example.android_navinside.databinding.ActivityMainBinding;
import com.example.android_navinside.databinding.FragmentHomeBinding;
import com.example.android_navinside.model.JobDao;
import com.example.android_navinside.persistence.MobileDatabase;
import com.example.android_navinside.network.interaction.JobWrapper;

import java.util.ArrayList;

import dagger.hilt.android.AndroidEntryPoint;


@AndroidEntryPoint
public class AuftragsuebersichtFragment extends Fragment implements HomeAdapter.ListItemClickListener{
    //https://developer.android.com/topic/libraries/view-binding

    private AuftragsUebersichtBinding binding;

    private Button captureButton;

    private Button NavigationStartenButton;

    private ImageButton syncButton;

    NavController navController;


    private HomeViewModel homeViewModel;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {


        binding = AuftragsUebersichtBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        NavHostFragment navHostFragment =
                (NavHostFragment) requireActivity().getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment_activity_main);
        assert navHostFragment != null;
        this.navController = navHostFragment.getNavController();


        captureButton = root.findViewById(R.id.redirect_to_add_waypoint);
        NavigationStartenButton = root.findViewById(R.id.redirect_to_add_start_navigation);
        syncButton = root.findViewById(R.id.synchronisation_button_Auftragsuebersicht);

        AuftragsuebersichtAdapter adapter = new AuftragsuebersichtAdapter(root.getContext(), this::onListItemClick);

        TextView userName = root.findViewById(R.id.welcome_text);
        //userName.setText("Hallo " + userData.getName());
        TextView LocationJob = root.findViewById(R.id.locations_text);
        //LocationJob.setText("Heute bist du in " + homeViewModel.getCurrentJobData().getValue().getJobWrapper().getLocation().getName() + "und sollst folgende Objekte warten:" );

        RecyclerView recyclerView = binding.auftragsuebersichtRecyclerView;
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(root.getContext()));

        homeViewModel = new ViewModelProvider(getActivity()).get(HomeViewModel.class);

        adapter.setObjectData(homeViewModel.createObjectData(homeViewModel.getCurrentJobData().getValue()));

        captureButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle the click event here
                // You can access the position of the clicked item via the 'position' variable
                startCaptureClicked();

            }
        });
        NavigationStartenButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle the click event here
                startNavigationClicked();
                // You can access the position of the clicked item via the 'position' variable
                //Navigation.findNavController(v).navigate((R.id.action_auftragsuebersicht_to_currentStepFragment));

            }
        });
        syncButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                                homeViewModel.getSyncJob().syncOnClick(homeViewModel.getCurrentJobData().getValue().getJobWrapper().getJob().getId());
            }
        });
        homeViewModel.getSyncJob().getWrapperLive().observe(getViewLifecycleOwner(), new Observer<JobWrapper>() {
            @Override
            public void onChanged(@Nullable JobWrapper jobWrapper) {

                Toast.makeText(
                        getContext().getApplicationContext(),
                        "retrieved Job From Database",
                        Toast.LENGTH_LONG).show();
                Log.d("SettingFrag", homeViewModel.getSyncJob().getWrapper().getJob().getId().toString());
            }
        });

        homeViewModel.getSyncJob().getJobInserter().getWrapped().observe(getViewLifecycleOwner(), new Observer<Boolean>() {
            @Override
            public void onChanged(Boolean aBoolean) {
                homeViewModel.getSyncJob().deleteEdgesAndNodes();
            }
        });
        homeViewModel.getSyncJob().getDeletedNodesAndEdges().observe(getViewLifecycleOwner(), new Observer<Boolean>() {
            @Override
            public void onChanged(Boolean aBoolean) {
                Toast.makeText(
                        getContext().getApplicationContext(),
                        "deleted",
                        Toast.LENGTH_LONG).show();
                Log.d("SettingFrag", homeViewModel.getSyncJob().getWrapper().getJob().getId().toString());
            }
        });


        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
    @Override
    public void onListItemClick(int position) {
    }

    public void startNavigationClicked() {
        Bundle payload = new Bundle();
        payload.putLong("jobId", homeViewModel.getCurrentJobData().getValue().getJobWrapper().getJob().getId());
        this.navController.navigate(R.id.action_auftragsuebersicht_to_currentStepFragment, payload);
    }
    private void startCaptureClicked() {
        Bundle payload = new Bundle();
        payload.putSerializable("jobData", homeViewModel.getCurrentJobData().getValue());
        this.navController.navigate(R.id.action_auftragsuebersicht_to_navigation_capture, payload);
    }
}
