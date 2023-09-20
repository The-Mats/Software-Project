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
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.android_navinside.databinding.AuftragsUebersichtBinding;
import com.example.android_navinside.R;
import com.example.android_navinside.databinding.ActivityMainBinding;
import com.example.android_navinside.databinding.FragmentHomeBinding;
import com.example.android_navinside.model.JobDao;
import com.example.android_navinside.model.Location;
import com.example.android_navinside.persistence.MobileDatabase;
import com.example.android_navinside.network.interaction.JobWrapper;
import com.example.android_navinside.ui.setting.UserData;

import java.util.ArrayList;

import dagger.hilt.android.AndroidEntryPoint;


@AndroidEntryPoint
public class AuftragsuebersichtFragment extends Fragment implements HomeAdapter.ListItemClickListener{
    //https://developer.android.com/topic/libraries/view-binding

    ArrayList<Jobtestmodel> Jobtestmodels = new ArrayList<>();


    private AuftragsUebersichtBinding binding;

    private Button captureButton;

    private Button NavigationStartenButton;

    NavController navController;
    private UserData userData;
    private Location location;

    private HomeAdapter homeAdapter;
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

        /*TODO: Fill the Database with value to Set the Username to welcome_text
          TODO: and the LocationJob to location_text
        */
        TextView userName = root.findViewById(R.id.welcome_text);
        //userName.setText("Hallo " + userData.getName());
        TextView LocationJob = root.findViewById(R.id.locations_text);
        //LocationJob.setText("Heute bist du in " + location.getName() + "und sollst folgende Objekte warten:");
        //LocationJob.setText("Heute bist du in " + homeViewModel.getCurrentJobData().getValue().getJobWrapper().getLocation().getName() + "und sollst folgende Objekte warten:" );
        RecyclerView recyclerView = binding.auftragsuebersichtRecyclerView;




        AuftragsuebersichtAdapter adapter = new AuftragsuebersichtAdapter(root.getContext(), this::onListItemClick);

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
        return root;
    }



    //Testing
    private void setUpJobModel () {
        String [] jobs = getResources().getStringArray(R.array.testjobtxt);
        String [] beschreibungen = getResources().getStringArray(R.array.testbeschreibungtxt);

        for (int i = 0; i<jobs.length; i++) {
            Jobtestmodels.add(new Jobtestmodel(jobs[i],beschreibungen[i]));

        }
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
        this.navController.navigate(R.id.action_auftragsuebersicht_to_navigation_capture);
    }

}
