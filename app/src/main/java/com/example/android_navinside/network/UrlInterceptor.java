package com.example.android_navinside.network;

import android.util.Log;

import androidx.annotation.NonNull;

import com.example.android_navinside.model.EncPrefManager;

import java.io.IOException;

import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

public class UrlInterceptor implements Interceptor{

    private EncPrefManager encPrefManager;

    public void setEncPrefManager(EncPrefManager encPrefManager) {
        this.encPrefManager = encPrefManager;
    }
    @NonNull
    @Override
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {


        Request request = chain.request();
        String internetUrl = "http://134.245.1.240:1800";
        String localUrl = "http://10.0.2.2:8080";
        String usedUrl;

        if (encPrefManager.connectToInternet()) {
            usedUrl = internetUrl;
        } else {
            usedUrl = localUrl;
        }

        Log.d("Interceptor", "Internet eingefügt");

        Request newRequest = request.newBuilder().url(
                request.url().toString()
                        .replace("http://localhost:8080", usedUrl)
        ).build();

        return chain.proceed(newRequest);
    }
}
