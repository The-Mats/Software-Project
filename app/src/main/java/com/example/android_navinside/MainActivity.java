package com.example.android_navinside;

import android.os.Bundle;
import android.util.Log;


import com.example.android_navinside.model.Node;
import com.example.android_navinside.model.TaskNodeCrossRef;
import com.example.android_navinside.network.auth.LoggedInUserManagerSingleton;
import com.example.android_navinside.network.interaction.JobInserter;
import com.example.android_navinside.network.interaction.JobWrapper;
import com.example.android_navinside.network.interaction.SpringDateAdapter;
import com.example.android_navinside.network.job.JobRepository;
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

import com.example.android_navinside.databinding.ActivityMainBinding;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Date;
//Database test imports
import com.example.android_navinside.persistence.MobileDatabase;
import com.example.android_navinside.model.Location;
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

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Scheduler;


@AndroidEntryPoint
public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    private NavController navController;

    public JobWrapper jobWrapper2;

    ArrayList<Usertestmodel> usertestmodels = new ArrayList<>();

    @Inject
    MobileDatabase database;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getSupportActionBar().hide();

        String jobName = "Hello";

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        BottomNavigationView navView = findViewById(R.id.nav_view);
        // Passing each menu ID as a set of Ids because each
        // menu should be considered as top level destinations.
        AppBarConfiguration appBarConfiguration = new AppBarConfiguration.Builder(
                R.id.navigation_home, R.id.navigation_capture, R.id.navigationFragment, R.id.navigation_login)
                .build();
        navController = Navigation.findNavController(this, R.id.nav_host_fragment_activity_main);
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
        NavigationUI.setupWithNavController(binding.navView, navController);

        // Test code
        //ExecutorService executor = Executors.newSingleThreadExecutor();
        //executor.execute(()-> {
        //           database.clearAllTables();
        //       });
        //executor.shutdown();
        Moshi moshi = new Moshi.Builder().add(new SpringDateAdapter()).build();
        JsonAdapter<JobWrapper> jobWrapperAdapter = moshi.adapter(JobWrapper.class);
        JobInserter inserter = new JobInserter(database);
        String json;
        try {
            InputStream inputStream = this.getAssets().open("bspJson.json");
            int size = inputStream.available();
            byte[] buffer = new byte[size];
            inputStream.read(buffer);
            json = new String(buffer, "UTF-8");
            JobWrapper jobWrapper = jobWrapperAdapter.fromJson(json);
            inserter.insertWrapper(jobWrapper);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
/*        ExecutorService executor = Executors.newSingleThreadExecutor();
        executor.execute(()-> {
            JobWrapper wrapper2 = inserter.getJobWrapperForJobId(1L);
            Log.d("TestWrap", "Location: " + wrapper2.getLocation().getName());
        });
        executor.shutdown();*/


 




        Node node = Node.createNewWaypoint("TestWay3",null, 2l);
        Node node2 = Node.createWaypoint(5L,"TestWay4",null, 2l);
        Location loc = new Location(2L, "hallo", "world");
        Location loc2 = new Location(2L, "hello", "world");
        ExecutorService executor1 = Executors.newSingleThreadExecutor();
        executor1.execute(()->{
            Runnable trans1 = new Runnable() {
                @Override
                public void run() {
                    Log.d("Test","before "+node.getId());
                    Completable c1 = database.getLocationDao().insertLocation(loc);
                    Completable c3 = Completable.complete();
                    Completable.mergeArray(c1,c3).subscribe(()-> Log.d("Test","succ"),throwable -> Log.e("Test","failure",throwable));
                    int test = database.getLocationDao().updateLocationReturnInt(loc2);
                    Log.d("Test","after "+ test);
                }
            };
            database.runInTransaction(trans1);
        });
        executor1.shutdown();

       /*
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


                Log.d("Test2", "TRY");
            });
                executor.shutdown();
        } catch (Exception e) {
            e.printStackTrace();
            Log.d("Test2", e.toString());
            // Handle the exception appropriately, e.g., log the error or display a message.
        }*/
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