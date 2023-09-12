package com.example.android_navinside.persistence;


import android.content.Context;

import androidx.room.Room;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;

import com.example.android_navinside.model.JobDao;
import com.example.android_navinside.model.WaypointDao;

@Module
@InstallIn({SingletonComponent.class})
public class MobileDatabaseModule {

    @Singleton
        @Provides
        public MobileDatabase provideDatabase(@ApplicationContext Context appContext) {
            return Room.databaseBuilder(appContext, MobileDatabase.class, "Mobile-Database")
                    .addTypeConverter(new Converter()).build();
        }

    @Singleton
    @Provides
    public JobDao provideJobDao(MobileDatabase database) {
        return database.getJobDao();
    }

    @Singleton
    @Provides
    public WaypointDao provideWaypointDao(MobileDatabase database) {
        return database.getWaypointDao();
    }
}
