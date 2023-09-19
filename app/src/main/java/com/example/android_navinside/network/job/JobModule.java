package com.example.android_navinside.network.job;


import com.example.android_navinside.network.HttpClientSingleton;
import com.example.android_navinside.network.interaction.SpringDateAdapter;
import com.squareup.moshi.Moshi;

import javax.inject.Inject;
import javax.inject.Singleton;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.moshi.MoshiConverterFactory;

@Module
@InstallIn(SingletonComponent.class)
public class JobModule {

    private final String BASE_URL_LOCALHOST = "http://localhost:8080";
    private final String BASE_URL_LOOPBACK_FOR_EMULATOR = "http://10.0.2.2:8080";
    private final String BASE_URL_SERVER = "http://134.245.1.240:1500";
    // Necessary for the mocking:
    /**
     * Set the currently used URL.
     */
    private String USED_URL = BASE_URL_LOOPBACK_FOR_EMULATOR;

    @Inject
    public JobModule() {
    }

    public JobModule(String url) {
        this.USED_URL = url;
    }

    public boolean switchUrl() {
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
    public JobService provideJobService() {

        return new Retrofit.Builder().baseUrl(USED_URL)
                .client(HttpClientSingleton.getOkHttpClient())
                .addCallAdapterFactory(RxJava3CallAdapterFactory.create())
                .addConverterFactory(MoshiConverterFactory.create(new Moshi.Builder().add(new SpringDateAdapter()).build())).build()
                .create(JobService.class);
    }
}
