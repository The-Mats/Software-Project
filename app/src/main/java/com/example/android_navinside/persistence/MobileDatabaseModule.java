package com.example.android_navinside.persistence;


import android.content.Context;

import androidx.room.Room;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;

import com.example.android_navinside.model.EdgeDao;
import com.example.android_navinside.model.JobDao;
import com.example.android_navinside.model.JobLogDao;
import com.example.android_navinside.model.LocationDao;
import com.example.android_navinside.model.MaintenanceObjectDao;
import com.example.android_navinside.model.TaskDao;
import com.example.android_navinside.model.TaskMaintenanceObjectCrossRefDao;
import com.example.android_navinside.model.WaypointDao;

@Module
@InstallIn({SingletonComponent.class})
public class MobileDatabaseModule {

    @Singleton
    @Provides
    public MobileDatabase provideDatabase(@ApplicationContext Context appContext) {
        return Room.databaseBuilder(appContext, MobileDatabase.class, "Mobile-Database")
                .build();
    }

    @Singleton
    @Provides
    public EdgeDao provideEdgeDao(MobileDatabase database) { return database.getEdgeDao(); }

    @Singleton
    @Provides
    public JobDao provideJobDao(MobileDatabase database) {
        return database.getJobDao();
    }

    @Singleton
    @Provides
    public JobLogDao provideJobLogDao(MobileDatabase database) {
        return database.getJobLogDao();
    }

    @Singleton
    @Provides
    public LocationDao provideLocationDao(MobileDatabase database) { return database.getLocationDao(); }

    @Singleton
    @Provides
    public MaintenanceObjectDao provideMaintenanceObjectDao(MobileDatabase database) { return database.getMaintenanceObjectDao();}

    @Singleton
    @Provides
    public TaskDao provideTaskDao(MobileDatabase database) {return database.getTaskDao();}

    @Singleton
    @Provides
    public TaskMaintenanceObjectCrossRefDao provideTaskMaintenanceObjectCrossRefDao(MobileDatabase database) { return database.getTaskMaintenanceObjectCrossRefDao();}

    @Singleton
    @Provides
    public WaypointDao provideWaypointDao(MobileDatabase database) { return database.getWaypointDao(); }
}
