package com.example.android_navinside.network.auth;

import com.example.android_navinside.ui.login.data.model.LoggedInUser;

import retrofit2.Call;
import retrofit2.http.POST;


public interface AuthService {
    @POST("/api/login")
    Call<LoggedInUser> login(String username, String password);

    // TODO: bei Logout alle Daten löschen
    @POST("/api/logout")
    Call<String> logout();
}


