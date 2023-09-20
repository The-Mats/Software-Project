package com.example.android_navinside.network.auth;

import androidx.datastore.preferences.protobuf.Empty;

import com.example.android_navinside.ui.login.data.model.LoggedInUser;

import retrofit2.Call;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;


public interface AuthService {

    @POST("/api-login")
    Call<LoggedInUser> login(@Header("username") String username, @Header("password") String password);

    
    // TODO: bei Logout alle Daten löschen
    @POST("/api/logout")
    Call<Void> logout();
}


