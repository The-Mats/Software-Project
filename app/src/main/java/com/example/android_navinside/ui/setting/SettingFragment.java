package com.example.android_navinside.ui.setting;

import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import com.example.android_navinside.R;
import com.example.android_navinside.databinding.FragmentSettingBinding;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class SettingFragment extends Fragment {

    private FragmentSettingBinding binding;

    private SettingViewModel settingViewModel;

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
                    settingViewModel.erasePreferences();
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
                    settingViewModel.erasePreferences();
                    Toast.makeText(
                            getContext().getApplicationContext(),
                            "logout successful",
                            Toast.LENGTH_LONG).show();
                    navController.navigate(R.id.action_navigation_setting_to_navigation_home);
                } else {
                    Toast.makeText(
                            getContext().getApplicationContext(),
                            "canceled",
                            Toast.LENGTH_LONG).show();
                }

            }
        });

        binding.buttonLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                settingViewModel.logout();
            }
        });
    }

}