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
import com.example.android_navinside.ui.home.HomeViewModel;
import com.example.android_navinside.ui.sync.SyncJob;
import com.example.android_navinside.network.interaction.JobWrapper;

import com.example.android_navinside.R;
import com.example.android_navinside.databinding.FragmentSettingBinding;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class SettingFragment extends Fragment {

    private FragmentSettingBinding binding;

    private SettingViewModel settingViewModel;

    private HomeViewModel homeViewModel;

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
        homeViewModel = new ViewModelProvider(this).get(HomeViewModel.class);

        //Willkommenstext zu Usernamen ändern
        UserData userData = new UserData(settingViewModel.getName());
        if (userData.getName() == null) {
            userData.setName("Currently not logged in.");
        }
        binding.setUserData(userData);

        NavHostFragment navHostFragment =
                (NavHostFragment) requireActivity().getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment_activity_main);
        assert navHostFragment != null;
        NavController navController = navHostFragment.getNavController();

        settingViewModel.getLogoutResult().observe(getViewLifecycleOwner(), new Observer<Boolean>() {
            @Override
            public void onChanged(@Nullable Boolean logoutResult) {
                if (logoutResult == null) {
                    return;
                }

                if (logoutResult) {

                    Toast.makeText(
                            getContext().getApplicationContext(),
                            "logout erfolgreich",
                            Toast.LENGTH_LONG).show();

                    navController.navigate(R.id.action_navigation_setting_to_navigation_login);
                } else {
                    Toast.makeText(
                            getContext().getApplicationContext(),
                            "logout fehlgeschlagen. Bitte überprüfen Sie die Verbindung!",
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

                if (LOADResult) {
                    settingViewModel.logout();
                } else {
                    navController.navigate(R.id.action_navigation_setting_to_navigation_home);
                }

            }
        });
        settingViewModel.getSyncJobs().getWrapped().observe(getViewLifecycleOwner(), new Observer<Boolean>() {
            @Override
            public void onChanged(Boolean aBoolean) {
                settingViewModel.getSyncJobs().sendJobs();
            }
        });

        settingViewModel.getSyncJobs().getSent().observe(getViewLifecycleOwner(), new Observer<Boolean>() {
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
        homeViewModel.getSyncJobs().getWrapperListLive().observe(getViewLifecycleOwner(), new Observer<List<JobWrapper>>() {
            @Override
            public void onChanged(List<JobWrapper> jobWrappers) {
                homeViewModel.setJobWrapperList(jobWrappers);
            }
        });
        settingViewModel.getNeedSync().observe(getViewLifecycleOwner(), new Observer<Boolean>() {
            @Override
            public void onChanged(Boolean aBoolean) {
                if(aBoolean) {
                    settingViewModel.logout();
                } else {
                    LogoutAlertDialogFragment logoutfragment = new LogoutAlertDialogFragment();
                    logoutfragment.show(getChildFragmentManager(), LogoutAlertDialogFragment.TAG);
                }
            }
        });


         binding.buttonLogout.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View view) {
                 settingViewModel.askForLogout();
             }
         });
        binding.buttonSync.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                settingViewModel.getSyncJobs().syncOnClick();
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