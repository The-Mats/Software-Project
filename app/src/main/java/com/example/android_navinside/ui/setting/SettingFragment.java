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
        binding.setUserData(userData);


        settingViewModel.getLogoutResult().observe(getViewLifecycleOwner(), new Observer<Integer>() {
            @Override
            public void onChanged(@Nullable Integer logoutResult) {
                if (logoutResult == null) {
                    return;
                }

                if (logoutResult == 0) {
                    // TODO:gültigen Navigation-Pfad zur Homeview eintragen, Drop DB
                    // this.navController.navigate(R.id.action_navigation_database_to_navigation_book, payload);
                }
                if (logoutResult == 2) {
                    Log.d("logout","Ichkomm hier an. wirrkrkrlriche");

                    NavHostFragment navHostFragment =
                            (NavHostFragment) requireActivity().getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment_activity_main);
                    assert navHostFragment != null;
                    NavController navController = navHostFragment.getNavController();

                    AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
                    builder.setMessage("Server lehnt logout ab. Bitte prüfe Sync")
                            .setTitle("Aaaaah Ogott Ogott");
                    builder.setPositiveButton("Ja dann lösch doch die Datenbank", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int id) {
                            // TODO: Drop DB
                            settingViewModel.erasePreferences();
                            // gültigen Navigation-Pfad zur Homeview eintragen
                            // this.navController.navigate(R.id.action_navigation_database_to_navigation_book, payload);
                        }
                    });
                    builder.setNegativeButton("Eingeloggt bleiben", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int id) {
                            // User cancelled the dialog
                        }
                    });

                    AlertDialog dialog = builder.create();

                }
                if (logoutResult == 1) {
                    Toast.makeText(
                            getContext().getApplicationContext(),
                            "Whoops, no connection to server",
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