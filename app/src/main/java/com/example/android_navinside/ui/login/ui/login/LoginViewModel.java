package com.example.android_navinside.ui.login.ui.login;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import android.util.Patterns;
import android.widget.Toast;

import com.example.android_navinside.network.auth.AuthRepository;
import com.example.android_navinside.network.auth.TokenManagerSingleton;
import com.example.android_navinside.ui.login.data.model.LoggedInUser;
import com.example.android_navinside.ui.login.R;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginViewModel extends ViewModel {
    
    private MutableLiveData<LoginResult> loginResult = new MutableLiveData<>();
    private AuthRepository loginRepository;

    private TokenManagerSingleton tokenManager;

    LoginViewModel(AuthRepository loginRepository) {
        this.loginRepository = loginRepository;
        tokenManager = TokenManagerSingleton.getInstance();
    }

    LiveData<LoginResult> getLoginResult() {
        return loginResult;
    }

    public void login(String username, String password) {
        // can be launched in a separate asynchronous job
        Call<LoggedInUser> result = loginRepository.login(username, password);

        result.enqueue(new Callback<LoggedInUser>() {
            @Override
            public void onResponse(Call<LoggedInUser> call, Response<LoggedInUser> response) {
                if (response.isSuccessful()) {
                    tokenManager.getTokenManager().saveToken(response.body().getToken());
                }
            }
            @Override
            public void onFailure(Call<LoggedInUser> call, Throwable t) {
                //TODO: Fragment soll ein Toast ausgegeben
            }
        });
    }

    public void loginDataChanged(String username, String password) {
        if (!isUserNameValid(username)) {
            //TODO: Fragment soll ein Toast ausgegeben
        } else if (!isPasswordValid(password)) {
            //TODO: Fragment soll ein Toast ausgegeben
        } else {
            //TODO: Fragment soll ein Toast ausgegeben
        }
    }

    // TODO: sinnvolle validation
    private boolean isUserNameValid(String username) {
        if (username == null) {
            return false;
        }
        if (username.contains("@")) {
            return Patterns.EMAIL_ADDRESS.matcher(username).matches();
        } else {
            return !username.trim().isEmpty();
        }
    }

    // TODO: sinnvolle validation
    private boolean isPasswordValid(String password) {
        return password != null && password.trim().length() > 5;
    }
}