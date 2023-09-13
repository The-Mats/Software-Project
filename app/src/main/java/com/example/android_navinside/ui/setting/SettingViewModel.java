package com.example.android_navinside.ui.setting;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.android_navinside.network.auth.AuthRepository;
import com.example.android_navinside.network.auth.LoggedInUserManagerSingleton;
import com.example.android_navinside.ui.login.data.model.LoggedInUser;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

@HiltViewModel
public class SettingViewModel extends ViewModel {

    private LoggedInUserManagerSingleton loggedInUserManager;

    private AuthRepository logoutRepository;


    /*  Used for reacting to login attempts in the view
    0 -> succesful logout
    1 -> server denied logout TODO: mehr Zustände an dieser Stelle? Wir erwarten sinnvolle Errors
    2 -> connection failed
 */
    private MutableLiveData<Integer> logoutResult = new MutableLiveData<>();

    @Inject
    public SettingViewModel(AuthRepository logoutRepository) {
        this.logoutRepository = logoutRepository;
        loggedInUserManager = LoggedInUserManagerSingleton.getInstance();
    }


    public LoggedInUserManagerSingleton getLoggedInUserManager() { return loggedInUserManager;}

    public LiveData<Integer> getLogoutResult() {
        return logoutResult;
    }
    public String getName() {
        return loggedInUserManager.getLoggedInUserManager().getName();
    }

    public void logout() {

        Call<String> result = logoutRepository.logout();

        result.enqueue(new Callback<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response) {
                if (response.isSuccessful()) {
                    //TODO: Drop DB und WL an HomeView
                    logoutResult.setValue(0);

                } else {
                    logoutResult.setValue(1);
                    //TODO: Sinnvolle Fehlermeldung "Server sagt nein"
                }
            }
            @Override
            public void onFailure(Call<String> call, Throwable t) {
                //TODO: Toast no connection
                logoutResult.setValue(2);
            }
        });

    }


    public void erasePreferences() {
        //TODO SharedPref löschen
    }
}
