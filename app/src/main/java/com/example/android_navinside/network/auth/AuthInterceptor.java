package com.example.android_navinside.network.auth;

import android.util.Log;

import androidx.annotation.NonNull;

import com.example.android_navinside.model.EncPrefManager;

import java.io.IOException;

import javax.inject.Inject;

import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

public class AuthInterceptor implements Interceptor{

    private EncPrefManager encPrefManager;

    public void setEncPrefManager(EncPrefManager encPrefManager) {
        this.encPrefManager = encPrefManager;
    }

    @NonNull
    @Override
    public Response intercept(@NonNull Chain chain) throws IOException {



        Request request = chain.request();

        //String token = LoggedInUserManagerSingleton.getInstance().getLoggedInUserManager().getToken();
        String token = encPrefManager.getToken();

        Log.d("Interceptor", request.url().toString());
        if (token != null) {
            Request newRequest = request.
                    newBuilder().
                    header("Authorization", "Bearer " + token).
                    build();
            return chain.proceed(newRequest);
        } else {
            return chain.proceed(request);
        }

    }
}
