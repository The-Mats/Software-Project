package com.example.android_navinside;

import android.os.Bundle;
import android.util.Log;


import com.example.android_navinside.network.auth.LoggedInUserManagerSingleton;
import com.example.android_navinside.ui.login.data.model.LoggedInUserManager;
import com.example.android_navinside.model.JobDao;
import com.example.android_navinside.model.Location;
import com.example.android_navinside.persistence.MobileDatabase;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.room.Insert;
import com.example.android_navinside.databinding.ActivityMainBinding;
import java.io.IOException;
import java.security.GeneralSecurityException;
//Database test imports
import com.example.android_navinside.persistence.MobileDatabase;
import com.example.android_navinside.model.Location;
import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import io.reactivex.rxjava3.core.Completable;


@AndroidEntryPoint
public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Inject
    MobileDatabase database;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        BottomNavigationView navView = findViewById(R.id.nav_view);
        // Passing each menu ID as a set of Ids because each
        // menu should be considered as top level destinations.
        AppBarConfiguration appBarConfiguration = new AppBarConfiguration.Builder(
                R.id.navigation_home, R.id.navigation_dashboard, R.id.navigation_notifications, R.id.navigation_login)
                .build();
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_activity_main);
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
        NavigationUI.setupWithNavController(binding.navView, navController);



        // Test code
        try {
            ExecutorService executor = Executors.newSingleThreadExecutor();
            executor.execute(() -> {
                database.clearAllTables();

                Location loc2 = new Location(3, "hallo", "world", 22);
                Completable c = database.getJobDao().insertLocation(loc2);
                c.subscribe(
                        () -> {
                            Log.d("Test2", "Suc");
                        },
                        throwable -> {
                            Log.d("Test2", throwable.getMessage());
                        }
                );
                Log.d("Test2", "TRY");
            });
                executor.shutdown();
        } catch (Exception e) {
            e.printStackTrace();
            Log.d("Test2", e.toString());
            // Handle the exception appropriately, e.g., log the error or display a message.
        }
        try {
            LoggedInUserManagerSingleton.getInstance().setLoggedInUserManager(new LoggedInUserManager(this));
        } catch (GeneralSecurityException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            if (database.getJobDao().getLocationCount() == 0) {
                Location loc1 = new Location(2, "hallo", "world", 22);
                database.getJobDao().insertLocation(loc1);
            }
        } catch (Exception e) {
            e.printStackTrace();
            // Handle the exception appropriately, e.g., log the error or display a message.
        }

    }

}