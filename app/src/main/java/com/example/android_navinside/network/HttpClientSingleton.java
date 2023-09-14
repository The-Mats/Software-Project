package com.example.android_navinside.network;

import com.example.android_navinside.network.auth.AuthInterceptor;

import okhttp3.OkHttpClient;

public class HttpClientSingleton {

    private static OkHttpClient okHttpClient;

    public static OkHttpClient getOkHttpClient() {
        if(okHttpClient == null) {
            okHttpClient = new OkHttpClient().newBuilder().addInterceptor(new AuthInterceptor()).build();
        }
        return okHttpClient;
    }
}
