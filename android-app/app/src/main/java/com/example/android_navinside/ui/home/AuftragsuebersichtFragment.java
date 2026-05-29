package com.example.android_navinside.ui.home;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.Button;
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

        AuftragsuebersichtAdapter adapter = new AuftragsuebersichtAdapter(root.getContext(), this::onListItemClick);


        RecyclerView recyclerView = binding.auftragsuebersichtRecyclerView;
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(root.getContext()));

        homeViewModel = new ViewModelProvider(getActivity()).get(HomeViewModel.class);

        adapter.setObjectData(homeViewModel.createObjectData(homeViewModel.getCurrentJobData().getValue()));

        if (homeViewModel.getName() != null) {
            TextView tview = root.findViewById(R.id.welcome_text);
            tview.setText("Hallo " +  homeViewModel.getName());
        }
        if (homeViewModel.getName() != null) {
            TextView tview2 = root.findViewById(R.id.locations_text);
            tview2.setText("Heute bist du in " + homeViewModel.getCurrentJobData().getValue().getJobWrapper().getLocation().getName() + " und sollst folgende Objekte warten:");
        }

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
        payload.putLong("jobId", homeViewModel.getCurrentJobData().getValue().getJobWrapper().getJob().getId());
        payload.putLong("taskId", homeViewModel.getCurrentJobData().getValue().getJobWrapper().getTask().getId());
        Log.d("Capture","This is the JobId that was transmitted: " + homeViewModel.getCurrentJobData().getValue().getJobWrapper().getJob().getId());
        this.navController.navigate(R.id.action_auftragsuebersicht_to_navigation_capture, payload);
    }
}
