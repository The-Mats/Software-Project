package com.example.android_navinside.ui.setting;

import android.app.Application;
import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.android_navinside.model.EncPrefManager;
import com.example.android_navinside.network.auth.AuthModule;
import com.example.android_navinside.network.auth.AuthRepository;
import com.example.android_navinside.network.auth.AuthService;
import com.example.android_navinside.network.auth.LoggedInUserManagerSingleton;
import com.example.android_navinside.network.interaction.JobWrapper;
import com.example.android_navinside.network.job.JobModule;
import com.example.android_navinside.network.job.JobRepository;
import com.example.android_navinside.network.node.NodeModule;
import com.example.android_navinside.ui.login.data.model.LoggedInUser;
import com.example.android_navinside.ui.login.data.model.LoggedInUserManager;

import javax.inject.Inject;
import javax.inject.Singleton;

import dagger.Module;
import dagger.hilt.android.lifecycle.HiltViewModel;
import com.example.android_navinside.ui.sync.SyncJob;
import com.example.android_navinside.ui.sync.SyncJobs;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import dagger.hilt.components.SingletonComponent;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.schedulers.Schedulers;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

@HiltViewModel
public class SettingViewModel extends ViewModel {

    private LoggedInUserManager loggedInUserManager;

    private AuthRepository logoutRepository;

    private JobModule jobModule;

    private NodeModule nodeModule;

    private AuthModule authModule;

    private SyncJobs syncJobs;

    private JobRepository jobRepository;

    private EncPrefManager encPrefManager;



    private MutableLiveData<Boolean> logoutResult = new MutableLiveData<>();

    private MutableLiveData<Boolean> LOADResult = new MutableLiveData<>();

    private MutableLiveData<Boolean> needSync = new MutableLiveData<>();


    @Inject
    public SettingViewModel(AuthRepository logoutRepository, JobRepository jobRepository, SyncJobs syncJobs, JobModule jobModule, NodeModule nodeModule, AuthModule authModule, EncPrefManager encPrefManager) {
        this.jobModule = jobModule;
        this.nodeModule = nodeModule;
        this.authModule = authModule;
        this.logoutRepository = logoutRepository;
        //loggedInUserManager = LoggedInUserManagerSingleton.getInstance().getLoggedInUserManager();
        this.syncJobs = syncJobs;
        this.encPrefManager = encPrefManager;
        this.jobRepository = jobRepository;

    }

    public void askForLogout() {
        jobRepository.findAllJobsThatNeedsSyncFromDatabase().
                observeOn(AndroidSchedulers.mainThread()).
                doAfterSuccess(joblist -> needSync.setValue(joblist.size() > 0)).
                subscribeOn(Schedulers.io()).
                subscribe(joblist -> Log.d("Setting", joblist.size() + "jobs"),
                        throwable -> Log.e("Setting", "no joblist retrieved", throwable));

    }

    public void logout()  {

        Call<Void> result = logoutRepository.logout();
        result.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    ExecutorService executor = Executors.newSingleThreadExecutor();
                    executor.execute(()-> {
                        jobRepository.deleteWholeDatabase();

                    });
                    encPrefManager.deleteAll();
                    logoutResult.setValue(true);
                } else {
                    logoutResult.setValue(false);
                }
            }
            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                logoutResult.setValue(false);
            }
        });
    }

    public boolean switchUrl() {
        return encPrefManager.switchUrl();
    }

    public void erasePreferences() {
        loggedInUserManager.deleteAll();
    }

    public SyncJobs getSyncJobs() {return this.syncJobs;}

    public LiveData<Boolean> getLogoutResult() { return logoutResult; }

    public LiveData<Boolean> getLOADResult() { return LOADResult; }

    public String getName() { return encPrefManager.getName(); }

    public void setLOADResult(Boolean res) { LOADResult.setValue(res); }

    public EncPrefManager getEncPrefManager() {
        return encPrefManager;
    }

    public MutableLiveData<Boolean> getNeedSync() { return needSync; }
}
