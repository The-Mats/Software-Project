package com.example.android_navinside.ui.login.ui.login;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import android.util.Log;
import android.util.Patterns;

import com.example.android_navinside.model.EncPrefManager;
import com.example.android_navinside.network.auth.AuthRepository;
import com.example.android_navinside.network.auth.AuthService;
import com.example.android_navinside.network.auth.LoggedInUserManagerSingleton;
import com.example.android_navinside.ui.login.data.model.LoggedInUser;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


@HiltViewModel
public class LoginViewModel extends ViewModel {

    /*  Used for reacting to login attempts in the view
        0 -> succesful login
        1 -> credentials invalid
        2 -> connection failed
     */
    private MutableLiveData<Integer> loginResult = new MutableLiveData<>();
    /*  Used for generating errors if credential strings are not reasonable before sending the request
    to the server
        0 -> username invalid
        1 -> password invalid
        2 -> input valid
     */
    private MutableLiveData<Integer> loginFormState = new MutableLiveData<>();
    private AuthRepository loginRepository;

    private EncPrefManager encPrefManager;
    private LoggedInUserManagerSingleton loggedInUserManager;

    @Inject
    public LoginViewModel(AuthRepository loginRepository, EncPrefManager encPrefManager) {
        this.loginRepository = loginRepository;
        this.encPrefManager = encPrefManager;
        loggedInUserManager = LoggedInUserManagerSingleton.getInstance();
    }

    LiveData<Integer> getLoginFormState() {
        return loginFormState;
    }

    LiveData<Integer> getLoginResult() {
        return loginResult;
    }

    public void login(String username, String password) {
        // The request to the server with retrofit
        Call<LoggedInUser> result = loginRepository.login(username, password);

        result.enqueue(new Callback<LoggedInUser>() {

            @Override
            public void onResponse(Call<LoggedInUser> call, Response<LoggedInUser> response) {
                if (response.isSuccessful()) {

                    //loggedInUserManager.getLoggedInUserManager().saveName(response.body().getDisplayName());
                    //loggedInUserManager.getLoggedInUserManager().saveToken(response.body().getToken());
                    //loggedInUserManager.getLoggedInUserManager().saveUserId(response.body().getUserId());
                    encPrefManager.saveName(response.body().getDisplayName());
                    encPrefManager.saveToken(response.body().getToken());
                    encPrefManager.saveUserId(response.body().getUserId());

                    //downloadJobs();
                    loginResult.setValue(0);

                }else {
                    loginResult.setValue(1);
                }
            }
            @Override
            public void onFailure(Call<LoggedInUser> call, Throwable t) {
                loginResult.setValue(2);
                Log.d("login", t.getMessage() + t.getStackTrace());
            }
        });
    }

    public void loginDataChanged(String username, String password) {
        if (!isUserNameValid(username)) {
            loginFormState.setValue(0);
        } else if (!isPasswordValid(password)) {
            loginFormState.setValue(1);
        } else {
            loginFormState.setValue(2);
        }
    }


    // TODO: sinnvolle validation
    private boolean isUserNameValid(String username) {
        if (username == null) {
            return false;
        }
        return !username.trim().isEmpty();
    }

    // TODO: sinnvolle validation
    private boolean isPasswordValid(String password) {
        return true;//password != null && password.trim().length() > 5;
    }

    public void resetLoginResult() {
        loginResult.setValue(null);
    }
}