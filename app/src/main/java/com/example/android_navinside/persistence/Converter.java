package com.example.android_navinside.persistence;

import androidx.annotation.NonNull;
import androidx.room.ProvidedTypeConverter;
import androidx.room.TypeConverter;

import com.example.android_navinside.model.Edge;
import com.example.android_navinside.model.Location;
import com.example.android_navinside.model.MaintenanceObject;
import com.example.android_navinside.model.TaskMaintenanceObjectCrossRef;
import com.example.android_navinside.model.Waypoint;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;

import com.example.android_navinside.model.Edge;
import com.example.android_navinside.model.Job;
import com.example.android_navinside.model.JobLog;
import com.example.android_navinside.model.Location;
import com.example.android_navinside.model.Task;
import com.example.android_navinside.model.Waypoint;
import com.example.android_navinside.model.MaintenanceObject;


public class Converter {

    JsonAdapter<Edge>  jsonEdgeAdapter = new Moshi.Builder().build().adapter(Edge.class);
    JsonAdapter<Job> jsonJobAdapter = new Moshi.Builder().build().adapter(Job.class);
    JsonAdapter<JobLog> jsonJobLogAdapter = new Moshi.Builder().build().adapter(JobLog.class);
    JsonAdapter<Location> jsonLocationAdapter = new Moshi.Builder().build().adapter(Location.class);
    JsonAdapter<MaintenanceObject> jsonMaintenanceObjectAdapter = new Moshi.Builder().build().adapter(MaintenanceObject.class);
    JsonAdapter<Task> jsonTaskAdapter = new Moshi.Builder().build().adapter(Task.class);
    JsonAdapter<Waypoint> jsonWaypointAdapter = new Moshi.Builder().build().adapter(Waypoint.class);
    JsonAdapter<TaskMaintenanceObjectCrossRef> jsonTaskMaintenanceObjectCrossRefAdapter = new Moshi.Builder().build().adapter(TaskMaintenanceObjectCrossRef.class);


    @TypeConverter
    public String edgeToJsonString(Edge edge){
        return jsonEdgeAdapter.toJson(edge);
    }

    @TypeConverter
    public Edge jsonStringToEdge(String string) {
        try {
            return jsonEdgeAdapter.fromJson(string);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new Edge();
    }

    @TypeConverter
    public String jobToJsonString(Job job){
        return jsonJobAdapter.toJson(job);
    }

    @TypeConverter
    public Job jsonStringToJob(String string) {
        try {
            return jsonJobAdapter.fromJson(string);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new Job();
    }

    @TypeConverter
    public String jobLogToJsonString(JobLog jobLog){
        return jsonJobLogAdapter.toJson(jobLog);
    }

    @TypeConverter
    public JobLog jsonStringToJobLog(String string) {
        try {
            return jsonJobLogAdapter.fromJson(string);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new JobLog();
    }

    @TypeConverter
    public String maintenanceObjectToJsonString(MaintenanceObject maintenanceObject){
        return jsonMaintenanceObjectAdapter.toJson(maintenanceObject);
    }

    @TypeConverter
    public MaintenanceObject jsonStringToMaintenanceObject(String string) {
        try {
            return jsonMaintenanceObjectAdapter.fromJson(string);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new MaintenanceObject();
    }

    @TypeConverter
    public String TaskToJsonString(Task task){
        return jsonTaskAdapter.toJson(task);
    }

    @TypeConverter
    public Task jsonStringToTask(String string) {
        try {
            return jsonTaskAdapter.fromJson(string);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new Task();
    }

    @TypeConverter
    public String WaypointToJsonString(Waypoint waypoint){
        return jsonWaypointAdapter.toJson(waypoint);
    }

    @TypeConverter
    public Waypoint jsonStringToWaypoint(String string) {
        try {
            return jsonWaypointAdapter.fromJson(string);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new Waypoint();
    }

    @TypeConverter
    public String TaskMaintenanceObjectCrossRefToJsonString(TaskMaintenanceObjectCrossRef taskMaintenanceObjectCrossRef){
        return jsonTaskMaintenanceObjectCrossRefAdapter.toJson(taskMaintenanceObjectCrossRef);
    }

    @TypeConverter
    public TaskMaintenanceObjectCrossRef jsonStringToTaskMaintenanceObjectCrossRef(String string) {
        try {
            return jsonTaskMaintenanceObjectCrossRefAdapter.fromJson(string);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new TaskMaintenanceObjectCrossRef();
    }

    @TypeConverter
    public static Date fromTimestamp(Long value) {
        return value == null ? null : new Date(value);
    }

    @TypeConverter
    public static Long dateToTimestamp(Date date) {
        return date == null ? null : date.getTime();
    }
}