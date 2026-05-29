package com.example.android_navinside.persistence;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.example.android_navinside.model.EdgeDao;
import com.example.android_navinside.model.Image;
import com.example.android_navinside.model.ImageDao;
import com.example.android_navinside.model.JobLogDao;
import com.example.android_navinside.model.LocationDao;
import com.example.android_navinside.model.Node;
import com.example.android_navinside.model.NodeDao;
import com.example.android_navinside.model.TaskDao;
import com.example.android_navinside.model.TaskNodeCrossRef;
import com.example.android_navinside.model.TaskNodeCrossRefDao;

import com.example.android_navinside.model.Edge;
import com.example.android_navinside.model.Job;
import com.example.android_navinside.model.JobDao;
import com.example.android_navinside.model.JobLog;
import com.example.android_navinside.model.Location;
import com.example.android_navinside.model.Task;

@Database(version = 1, entities = {Edge.class, Job.class, JobLog.class, Location.class, Task.class, Node.class, TaskNodeCrossRef.class, Image.class})
@TypeConverters({Converter.class})
public abstract class MobileDatabase extends RoomDatabase{
    public abstract EdgeDao getEdgeDao();
    public abstract JobDao getJobDao();
    public abstract JobLogDao getJobLogDao();
    public abstract LocationDao getLocationDao();
    public abstract TaskDao getTaskDao();
    public abstract NodeDao getNodeDao();
    public abstract TaskNodeCrossRefDao getTaskNodeCrossRefDao();
    public abstract ImageDao getImageDao();
}
