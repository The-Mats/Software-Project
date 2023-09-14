package com.example.android_navinside;

import android.os.Bundle;
import android.util.Log;


import com.example.android_navinside.model.Waypoint;
import com.example.android_navinside.network.auth.LoggedInUserManagerSingleton;
import com.example.android_navinside.network.job.JobRepository;
import com.example.android_navinside.ui.home.HomeAdapter;
import com.example.android_navinside.ui.home.Usertestmodel;
import com.example.android_navinside.ui.login.data.model.LoggedInUserManager;
import com.example.android_navinside.model.JobDao;
import com.example.android_navinside.model.Location;
import com.example.android_navinside.persistence.MobileDatabase;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import androidx.databinding.DataBindingUtil;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Insert;
import com.example.android_navinside.databinding.ActivityMainBinding;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Date;
//Database test imports
import com.example.android_navinside.persistence.MobileDatabase;
import com.example.android_navinside.model.Location;
import com.example.android_navinside.model.Edge;
import com.example.android_navinside.model.JobLog;
import com.example.android_navinside.model.JobDao;
import com.example.android_navinside.model.MaintenanceObject;
import com.example.android_navinside.model.Task;
import com.example.android_navinside.model.TaskMaintenanceObjectCrossRef;
import com.example.android_navinside.model.Waypoint;
import com.example.android_navinside.model.WaypointDao;
import com.example.android_navinside.model.Job;

import javax.inject.Inject;
/*
import com.example.android_navinside.databinding.PlainActivityBinding;
*/
import dagger.hilt.android.AndroidEntryPoint;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import io.reactivex.rxjava3.core.Completable;


@AndroidEntryPoint
public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    private NavController navController;

    ArrayList<Usertestmodel> usertestmodels = new ArrayList<>();

    @Inject
    MobileDatabase database;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        RecyclerView recyclerView = findViewById(R.id.home_recycler_view);

        setUpUserModel();

        HomeAdapter adapter = new HomeAdapter(this,usertestmodels);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        /*
        ActivityMainBinding binding = DataBindingUtil.setContentView(this, R.layout.job_item);
        JobRepository jobRepository2 = new JobRepository("Carl");
        binding.setname("Your name");

        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


*/



        BottomNavigationView navView = findViewById(R.id.nav_view);
        // Passing each menu ID as a set of Ids because each
        // menu should be considered as top level destinations.
        AppBarConfiguration appBarConfiguration = new AppBarConfiguration.Builder(
                R.id.navigation_home, R.id.navigation_dashboard, R.id.navigation_notifications, R.id.navigation_login)
                .build();
        navController = Navigation.findNavController(this, R.id.nav_host_fragment_activity_main);
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
        NavigationUI.setupWithNavController(binding.navView, navController);



        // Test code
        try {
            ExecutorService executor = Executors.newSingleThreadExecutor();
            executor.execute(() -> {
                byte[] img = new byte[10];
                Date date = new Date();
                Waypoint waypoint2 = new Waypoint(2L,"test1",img,2L);
                Waypoint waypoint1 = new Waypoint(3L,"test2",img,2L);
                Edge edge = new Edge(2L,"hallo",img,2L,waypoint1.getId(),waypoint2.getId());
                Job job = new Job(2L,date,2L);
                JobLog joblog = new JobLog(2L,date,2L,2L);
                Location loc = new Location(2L, "hallo", "world");
                MaintenanceObject maintenanceobject = new MaintenanceObject("hallo",date,2L,4L,"hallo",img,2L);
                Task task = new Task(2L,date,"hello",2L, null);
                TaskMaintenanceObjectCrossRef taskmaintenanceobjectcrossref = new  TaskMaintenanceObjectCrossRef(2L,2L);


                Completable c = database.getWaypointDao().insertWaypoint(waypoint1);
                c.subscribe(
                        () -> {
                            Log.d("Test2", "Suc");
                        },
                        throwable -> {
                            Log.d("Test2", throwable.getMessage());
                        }
                );
                Completable c2 = database.getTaskDao().updateTask(task);
                c2.subscribe(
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
    }


    private void setUpUserModel () {
        String [] usernames = getResources().getStringArray(R.array.testusertxt);

        for (int i = 0; i<usernames.length; i++) {
            usertestmodels.add(new Usertestmodel(usernames[i]));

        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        return navController.navigateUp() || super.onSupportNavigateUp();
    }
}