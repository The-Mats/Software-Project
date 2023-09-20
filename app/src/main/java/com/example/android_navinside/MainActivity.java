package com.example.android_navinside;

import android.os.Bundle;
import android.util.Log;


import com.example.android_navinside.model.EncPrefManager;

import com.example.android_navinside.model.Node;
import com.example.android_navinside.network.auth.LoggedInUserManagerSingleton;
import com.example.android_navinside.network.interaction.JobInserter;
import com.example.android_navinside.network.interaction.JobWrapper;
import com.example.android_navinside.network.interaction.SpringDateAdapter;
import com.example.android_navinside.ui.home.JobData;
import com.example.android_navinside.ui.login.data.model.LoggedInUserManager;
import com.example.android_navinside.model.Location;
import com.example.android_navinside.persistence.MobileDatabase;
import com.example.android_navinside.ui.login.ui.login.LoginViewModel;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.example.android_navinside.databinding.ActivityMainBinding;

import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
//Database test imports
import com.example.android_navinside.model.Edge;
import com.example.android_navinside.model.JobLog;
import com.example.android_navinside.model.Task;
import com.example.android_navinside.model.Job;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;

import javax.inject.Inject;
/*
import com.example.android_navinside.databinding.PlainActivityBinding;
*/
import dagger.hilt.android.AndroidEntryPoint;
import io.reactivex.rxjava3.core.Completable;


@AndroidEntryPoint
public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    private NavController navController;


    @Inject
    MobileDatabase database;
    @Inject
    EncPrefManager encPrefManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //getSupportActionBar().hide();

        String jobName = "Hello";

        // Hier soll im Managersingleton encrypted shared pref intialisiert werden
        try {
            encPrefManager.setContextFromMainActivity(this);
        } catch (GeneralSecurityException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        BottomNavigationView navView = findViewById(R.id.nav_view);
        // Passing each menu ID as a set of Ids because each
        // menu should be considered as top level destinations.
        AppBarConfiguration appBarConfiguration = new AppBarConfiguration.Builder(
                R.id.navigation_home, R.id.navigation_capture, R.id.navigation_setting, R.id.navigation_login)
                .build();
        navController = Navigation.findNavController(this, R.id.nav_host_fragment_activity_main);
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
        NavigationUI.setupWithNavController(binding.navView, navController);


        try {
            LoggedInUserManagerSingleton.getInstance().setLoggedInUserManager(new LoggedInUserManager(this));
        } catch (GeneralSecurityException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public boolean onSupportNavigateUp() {
        
        return navController.navigateUp() || super.onSupportNavigateUp();
    }


}