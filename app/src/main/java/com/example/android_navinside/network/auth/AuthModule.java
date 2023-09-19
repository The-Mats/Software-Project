package com.example.android_navinside.network.auth;

import android.util.Log;

import com.example.android_navinside.network.HttpClientSingleton;

import javax.inject.Inject;
import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;
import okhttp3.Credentials;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.moshi.MoshiConverterFactory;
import retrofit2.http.Headers;

@Module
@InstallIn(SingletonComponent.class)
public class AuthModule {

    private static final String BASE_URL_LOCALHOST = "http://localhost:8080";
    private static final String BASE_URL_LOOPBACK_FOR_EMULATOR = "http://10.0.2.2:8080";
    private static final String BASE_URL_SERVER = "http://134.245.1.240:1500";
    // Necessary for the mocking:
    /**
     * Set the currently used URL.
     */
    private static String USED_URL = BASE_URL_LOOPBACK_FOR_EMULATOR ;
    @Inject
    public AuthModule() {
    }

    public AuthModule(String url) {
        this.USED_URL = url;
    }

    public static boolean switchUrl() {
        if (USED_URL.equals(BASE_URL_LOOPBACK_FOR_EMULATOR)) {
            USED_URL = BASE_URL_SERVER;
            return true;
        } else {
            USED_URL = BASE_URL_LOOPBACK_FOR_EMULATOR;
            return false;
        }
    }

    @Singleton
    @Provides
    public AuthService provideAuthService() {

        String url = "fsefse";
        Log.d("AuthModule", USED_URL);

        return new Retrofit.Builder().baseUrl(USED_URL)
                .client(HttpClientSingleton.getOkHttpClient())
                .addCallAdapterFactory(RxJava3CallAdapterFactory.create())
                .addConverterFactory(MoshiConverterFactory.create()).build()
                .create(AuthService.class);
    }

}
