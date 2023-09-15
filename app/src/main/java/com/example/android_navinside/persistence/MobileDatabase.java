package com.example.android_navinside.persistence;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.example.android_navinside.model.EdgeDao;
import com.example.android_navinside.model.JobLogDao;
import com.example.android_navinside.model.LocationDao;
import com.example.android_navinside.model.MaintenanceObject;
import com.example.android_navinside.model.MaintenanceObjectDao;
import com.example.android_navinside.model.TaskDao;
import com.example.android_navinside.model.TaskMaintenanceObjectCrossRef;
import com.example.android_navinside.model.TaskMaintenanceObjectCrossRefDao;
import com.example.android_navinside.model.WaypointDao;

import com.example.android_navinside.model.Edge;
import com.example.android_navinside.model.Job;
import com.example.android_navinside.model.JobDao;
import com.example.android_navinside.model.JobLog;
import com.example.android_navinside.model.Location;
import com.example.android_navinside.model.Task;
import com.example.android_navinside.model.Waypoint;

@Database(version = 1, entities = {Edge.class, Job.class, JobLog.class, Location.class, MaintenanceObject.class, Task.class, Waypoint.class, TaskMaintenanceObjectCrossRef.class})
@TypeConverters({Converter.class})
public abstract class MobileDatabase extends RoomDatabase{
    public abstract EdgeDao getEdgeDao();
    public abstract JobDao getJobDao();
    public abstract JobLogDao getJobLogDao();
    public abstract LocationDao getLocationDao();
    public abstract MaintenanceObjectDao getMaintenanceObjectDao();
    public abstract TaskDao getTaskDao();
    public abstract WaypointDao getWaypointDao();
    public abstract TaskMaintenanceObjectCrossRefDao getTaskMaintenanceObjectCrossRefDao();
}
