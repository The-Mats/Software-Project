package com.example.android_navinside.ui.setting;

import android.content.res.AssetManager;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import com.example.android_navinside.network.auth.LoggedInUserManagerSingleton;
import com.example.android_navinside.network.interaction.SpringDateAdapter;
import com.example.android_navinside.ui.sync.SyncJob;
import com.example.android_navinside.network.interaction.JobWrapper;

import com.example.android_navinside.R;
import com.example.android_navinside.databinding.FragmentSettingBinding;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;

import java.io.IOException;
import java.io.InputStream;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class SettingFragment extends Fragment {

    private FragmentSettingBinding binding;

    private SettingViewModel settingViewModel;

    private SyncJob syncJob;

    public SettingViewModel getSettingViewModel() {
        return settingViewModel;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentSettingBinding.inflate(inflater, container, false);

        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        settingViewModel = new ViewModelProvider(this).get(SettingViewModel.class);
        syncJob = settingViewModel.getSyncJob();

        Moshi moshi = new Moshi.Builder().add(new SpringDateAdapter()).build();
        JsonAdapter<JobWrapper> jobWrapperAdapter = moshi.adapter(JobWrapper.class);
        AssetManager assetManager = getContext().getAssets();
        String json;
        try {
            InputStream inputStream = assetManager.open("bspJson2.json");
            int size = inputStream.available();
            byte[] buffer = new byte[size];
            inputStream.read(buffer);
            json = new String(buffer, "UTF-8");
            this.syncJob.setJobWrapper(jobWrapperAdapter.fromJson(json));

        } catch (IOException e) {
            throw new RuntimeException(e);
        }





        //Willkommenstext zu Usernamen ändern
        UserData userData = new UserData(settingViewModel.getName());
        if (userData.getName() == null) {
            userData.setName("Currently not logged in.");
        }
        /*
        Habe ich vorerst auskommentiert, da ich die XML so verändert habe, dass der Name bei den Settings nicht angezeigt wird

         */
        //binding.setUserData(userData);

        NavHostFragment navHostFragment =
                (NavHostFragment) requireActivity().getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment_activity_main);
        assert navHostFragment != null;
        NavController navController = navHostFragment.getNavController();

        settingViewModel.getLogoutResult().observe(getViewLifecycleOwner(), new Observer<Integer>() {
            @Override
            public void onChanged(@Nullable Integer logoutResult) {
                if (logoutResult == null) {
                    return;
                }

                if (logoutResult == 0) {
                    // TODO: Drop DB
                    //LoggedInUserManagerSingleton.getInstance().getLoggedInUserManager().deleteAll();
                    settingViewModel.getEncPrefManager().deleteAll();
                    //Log.d("logout", LoggedInUserManagerSingleton.getInstance().getLoggedInUserManager().getName());
                    Log.d("logout", settingViewModel.getEncPrefManager().getName());
                    Log.d("logout", "Howwww");
                    Toast.makeText(
                            getContext().getApplicationContext(),
                            "logout successful",
                            Toast.LENGTH_LONG).show();

                    navController.navigate(R.id.action_navigation_setting_to_navigation_home);
                }
                if (logoutResult == 2) {
                    // TODO vertauscht
                    LogoutAlertDialogFragment logoutfragment = new LogoutAlertDialogFragment();
                    logoutfragment.show(getChildFragmentManager(), LogoutAlertDialogFragment.TAG);

                }
                if (logoutResult == 1) {
                    Toast.makeText(
                            getContext().getApplicationContext(),
                            "Whoops, no connection to server",
                            Toast.LENGTH_LONG).show();

                }
            }
        });

        settingViewModel.getLOADResult().observe(getViewLifecycleOwner(), new Observer<Boolean>() {
            @Override
            public void onChanged(@Nullable Boolean LOADResult) {
                if (LOADResult == null) {
                    return;
                }
                Log.d("SettingFragment", "Button wurde gedrückt");

                if (LOADResult) {
                    // TODO: Drop DB
                    //LoggedInUserManagerSingleton.getInstance().getLoggedInUserManager().deleteAll();
                    settingViewModel.getEncPrefManager().deleteAll();
                    Toast.makeText(
                            getContext().getApplicationContext(),
                            "logout successful",
                            Toast.LENGTH_LONG).show();
                    //Log.d("logout", LoggedInUserManagerSingleton.getInstance().getLoggedInUserManager().getName());
                    Log.d("logout", settingViewModel.getEncPrefManager().getName());
                    navController.navigate(R.id.action_navigation_setting_to_navigation_home);
                } else {
                    Toast.makeText(
                            getContext().getApplicationContext(),
                            "canceled",
                            Toast.LENGTH_LONG).show();
                }

            }
        });
        
        settingViewModel.getSyncJob().getWrapperLive().observe(getViewLifecycleOwner(), new Observer<JobWrapper>() {
                    @Override
                    public void onChanged(@Nullable JobWrapper jobWrapper) {

                        Toast.makeText(
                            getContext().getApplicationContext(),
                            "retrieved Job From Database",
                            Toast.LENGTH_LONG).show();
                                    Log.d("SettingFrag", syncJob.getWrapper().getJob().getId().toString());
                    }
        });

        syncJob.getJobInserter().getWrapped().observe(getViewLifecycleOwner(), new Observer<Boolean>() {
            @Override
            public void onChanged(Boolean aBoolean) {
                syncJob.deleteEdgesAndNodes();
            }
        });
        syncJob.getDeletedNodesAndEdges().observe(getViewLifecycleOwner(), new Observer<Boolean>() {
            @Override
            public void onChanged(Boolean aBoolean) {
                Toast.makeText(
                        getContext().getApplicationContext(),
                        "deleted",
                        Toast.LENGTH_LONG).show();
                Log.d("SettingFrag", syncJob.getWrapper().getJob().getId().toString());
            }
        });

         binding.buttonLogout.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View view) {
                 settingViewModel.logout();
             }
         });
        binding.buttonSync.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                settingViewModel.getSyncJob().syncOnClick(1L);
            }
        });

        binding.buttonSwitchurl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (settingViewModel.switchUrl()) {
                    Toast.makeText(
                            getContext().getApplicationContext(),
                            "URL switched to Server",
                            Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(
                            getContext().getApplicationContext(),
                            "URL switched to Local(Emulator)",
                            Toast.LENGTH_LONG).show();
                }
            }
        });

    }

}