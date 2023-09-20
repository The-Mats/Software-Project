package com.example.android_navinside.network.auth;

import androidx.datastore.preferences.protobuf.Empty;

import com.example.android_navinside.ui.login.data.model.LoggedInUser;

import javax.inject.Inject;

import retrofit2.Call;

/**
 * Class that requests authentication and user information from the remote data source and
 * maintains an in-memory cache of login status and user credentials information.
 */
public class AuthRepository {


    private final AuthService authService;


    @Inject
    public AuthRepository(AuthService authService) {
        this.authService = authService;

    }

    public Call<Void> logout() { return authService.logout(); }

    public Call<LoggedInUser> login(String username, String password) { return authService.login(username, password); }
}