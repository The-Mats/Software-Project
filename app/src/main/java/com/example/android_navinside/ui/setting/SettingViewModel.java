package com.example.android_navinside.ui.setting;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.android_navinside.network.auth.AuthModule;
import com.example.android_navinside.network.auth.AuthRepository;
import com.example.android_navinside.network.auth.LoggedInUserManagerSingleton;
import com.example.android_navinside.network.job.JobModule;
import com.example.android_navinside.network.node.NodeModule;
import com.example.android_navinside.ui.login.data.model.LoggedInUser;
import com.example.android_navinside.ui.login.data.model.LoggedInUserManager;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import com.example.android_navinside.ui.sync.SyncJob;
import com.example.android_navinside.ui.sync.SyncJobs;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

@HiltViewModel
public class SettingViewModel extends ViewModel {

    private SyncJobs syncJobs;
    private LoggedInUserManager loggedInUserManager;

    private AuthRepository logoutRepository;

    private JobModule jobModule;

    private NodeModule nodeModule;

    private AuthModule authModule;

    private SyncJob syncJob;


    /*  Used for reacting to login attempts in the view
    0 -> succesful logout
    1 -> server denied logout TODO: mehr Zustände an dieser Stelle? Wir erwarten sinnvolle Errors
    2 -> connection failed
 */
    private MutableLiveData<Integer> logoutResult = new MutableLiveData<>();

    private MutableLiveData<Boolean> LOADResult = new MutableLiveData<>();


    @Inject
    public SettingViewModel(AuthRepository logoutRepository, SyncJob syncJob, JobModule jobModule, NodeModule nodeModule, AuthModule authModule, SyncJobs syncJobs) {
        this.jobModule = jobModule;
        this.nodeModule = nodeModule;
        this.authModule = authModule;
        this.logoutRepository = logoutRepository;
        loggedInUserManager = LoggedInUserManagerSingleton.getInstance().getLoggedInUserManager();
        this.syncJob = syncJob;
        this.syncJobs = syncJobs;

    }
    public SyncJob getSyncJob() {return this.syncJob;}

    public SyncJobs getSyncJobs() { return syncJobs; }

    public LoggedInUserManager getLoggedInUserManager() { return loggedInUserManager; }

    public LiveData<Integer> getLogoutResult() { return logoutResult; }
    
    public LiveData<Boolean> getLOADResult() { return LOADResult; }
        
    public String getName() { return loggedInUserManager.getName(); }
    
    public void setLOADResult(Boolean res) { LOADResult.setValue(res); }


    public void logout() {
        //TODO: Hier muss zunächst versucht werden, die DB zu Synchen (LogoutResultObserver muss später in Synchobserver teilweise übertragen werden)

        Call<String> result = logoutRepository.logout();
        result.enqueue(new Callback<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response) {
                if (response.isSuccessful()) {
                    logoutResult.setValue(0);

                } else {
                    logoutResult.setValue(1);
                    //TODO: Sinnvolle Fehlermeldung "Server sagt nein"
                }
            }
            @Override
            public void onFailure(Call<String> call, Throwable t) {
                logoutResult.setValue(2);
            }
        });
    }

    public boolean switchUrl() {
        nodeModule.switchUrl();
        authModule.switchUrl();
        return jobModule.switchUrl();
    }

    public void erasePreferences() {
        loggedInUserManager.deleteAll();
    }
}
