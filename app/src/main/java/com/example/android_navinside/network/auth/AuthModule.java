package com.example.android_navinside.network.auth;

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

@Module
@InstallIn(SingletonComponent.class)
public class AuthModule {

    private final String BASE_URL_LOCALHOST = "http://localhost:8080";
    private final String BASE_URL_LOOPBACK_FOR_EMULATOR = "http://10.0.2.2:8080";
    // Necessary for the mocking:
    /**
     * Set the currently used URL.
     */
    private String USED_URL = BASE_URL_LOOPBACK_FOR_EMULATOR;

    public AuthModule() {
    }

    public AuthModule(String url) {
        this.USED_URL = url;
    }

    @Singleton
    @Provides
    public AuthService provideAuthService() {

        //OkHttpClient okHttpClient = new OkHttpClient().newBuilder().addInterceptor(chain -> {
        //    Request originalRequest = chain.request();
//
        //    Request.Builder builder = originalRequest.newBuilder().header("Authorization",
        //            Credentials.basic("admin", "password"));
//
        //    Request newRequest = builder.build();
        //    return chain.proceed(newRequest);
        //}).build();

        OkHttpClient okHttpClient = new OkHttpClient().newBuilder().addInterceptor(new AuthInterceptor()).build();

        return new Retrofit.Builder().baseUrl(USED_URL)
                .client(okHttpClient)
                .addCallAdapterFactory(RxJava3CallAdapterFactory.create())
                .addConverterFactory(MoshiConverterFactory.create()).build()
                .create(AuthService.class);
    }

}
