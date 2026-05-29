package com.example.android_navinside.network;

import com.example.android_navinside.model.EncPrefManager;
import com.example.android_navinside.network.auth.AuthInterceptor;

import javax.inject.Inject;
import javax.inject.Singleton;

import okhttp3.OkHttpClient;

@Singleton
public class HttpClient {

    EncPrefManager encPrefManager;

    @Inject
    public HttpClient (EncPrefManager encPrefManager) {
        this.encPrefManager = encPrefManager;
    }

    public OkHttpClient getOkHttpClient() {
        AuthInterceptor authInterceptor = new AuthInterceptor();
        authInterceptor.setEncPrefManager(encPrefManager);
        UrlInterceptor urlInterceptor = new UrlInterceptor();
        urlInterceptor.setEncPrefManager(encPrefManager);
            return new OkHttpClient().
                    newBuilder().
                    addInterceptor(urlInterceptor).
                    addInterceptor(authInterceptor).
                    build();
    }
}
