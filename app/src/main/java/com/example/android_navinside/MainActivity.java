package com.example.android_navinside;

import android.os.Bundle;
import android.util.Log;


import com.example.android_navinside.model.Node;
import com.example.android_navinside.model.TaskNodeCrossRef;
import com.example.android_navinside.network.auth.LoggedInUserManagerSingleton;
import com.example.android_navinside.network.job.JobRepository;
import com.example.android_navinside.ui.login.data.model.LoggedInUserManager;
import com.example.android_navinside.model.Location;
import com.example.android_navinside.persistence.MobileDatabase;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import androidx.databinding.DataBindingUtil;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.example.android_navinside.databinding.ActivityMainBinding;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Date;
//Database test imports
import com.example.android_navinside.model.Edge;
import com.example.android_navinside.model.JobLog;
import com.example.android_navinside.model.Task;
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

    @Inject
    MobileDatabase database;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getSupportActionBar().hide();

        String jobName = "Hello";

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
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
                R.id.navigation_home, R.id.currentStepFragment, R.id.navigation_notifications, R.id.navigation_login)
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
                Node node2 =  Node.createWaypoint(2L,"test1",img);
                Node node1 = Node.createWaypoint(3L,"test2",img);
                Node node3 = Node.createMaintenanceObject(4L,"test2",img,"img",date,2L);
                Edge edge = new Edge(4L,"hallo",img,2L, 3423L, 4L);
                Edge edge2 = new Edge(1L,"hallo2",img,2L, node1.getId(), node3.getId());
                Job job = new Job(2L,date,2L);
                JobLog joblog = new JobLog(2L,date,4L,2L);
                Location loc = new Location(2L, "hallo", "world");
                // MaintenanceObject maintenanceobject = new MaintenanceObject("hallo",date,2L,4L,"hallo",img,2L);
                Task task = new Task(2L,date,"hello",2L, null);
                // TaskNodeCrossRef taskmaintenanceobjectcrossref = new TaskNodeCrossRef(2L,2L);
                Runnable transaction = new Runnable() {
                    @Override
                    public void run() {
                        try {
                            // database.getJobDao().updateNeedsSyncUpdateByJobLogId(2L, true);
                            Completable c1 = database.getJobLogDao().insertJobLog(joblog);
                            c1.subscribe(()->{}, throwable -> {Log.d("Test3", throwable.getMessage());});
                            database.getJobDao().updateNeedsSyncUpdateByJobLogId(2L, true).subscribe(()->{}, throwable -> {Log.d("Test3", throwable.getMessage());});
                            Log.d("Test3", "Suc");
                        }catch (Exception e ){
                            Log.e("Test3",e.getMessage());
                        }
                    }
                };

                database.runInTransaction(transaction);
                Completable c00 = database.getLocationDao().insertLocation(loc);
                Completable c01 = database.getJobDao().insertJob(job);
                /*
                c00.subscribe(
                        () -> {
                            Log.d("Test2", "Suc");
                        },
                        throwable -> {
                            Log.d("Test2", throwable.getMessage());
                        }
                );
                Completable c0 = database.getTaskDao().insertTask(task);
                c0.subscribe(
                        () -> {
                            Log.d("Test2", "Suc");
                        },
                        throwable -> {
                            Log.d("Test2", throwable.getMessage());
                        }
                );
                Completable c = database.getJobDao().insertJob(job);
                c.subscribe(
                        () -> {
                            Log.d("Test2", "Suc");
                        },
                        throwable -> {
                            Log.d("Test2", throwable.getMessage());
                        }
                );
                Completable c2 = database.getMaintenanceObjectDao().insertMaintenanceObject(node3);
                c2.subscribe(
                        () -> {
                            Log.d("Test2", "Suc");
                        },
                        throwable -> {
                            Log.d("Test2", throwable.getMessage());
                        }
                );
                Completable c3 = database.getMaintenanceObjectDao().insertMaintenanceObject(node3);
                c3.subscribe(
                        () -> {
                            Log.d("Test2", "Suc");
                        },
                        throwable -> {
                            Log.d("Test2", throwable.getMessage());
                        }
                );

                 */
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

    @Override
    public boolean onSupportNavigateUp() {
        return navController.navigateUp() || super.onSupportNavigateUp();
    }
}