package com.example.android_navinside.persistence;

import androidx.room.TypeConverter;

import com.example.android_navinside.model.Edge;
import com.example.android_navinside.model.Location;
import com.example.android_navinside.model.Node;
import com.example.android_navinside.model.TaskNodeCrossRef;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;

import java.io.IOException;
import java.util.Date;

import com.example.android_navinside.model.Job;
import com.example.android_navinside.model.JobLog;
import com.example.android_navinside.model.Task;


public class Converter {

    JsonAdapter<Edge>  jsonEdgeAdapter = new Moshi.Builder().build().adapter(Edge.class);
    JsonAdapter<Job> jsonJobAdapter = new Moshi.Builder().build().adapter(Job.class);
    JsonAdapter<JobLog> jsonJobLogAdapter = new Moshi.Builder().build().adapter(JobLog.class);
    JsonAdapter<Location> jsonLocationAdapter = new Moshi.Builder().build().adapter(Location.class);
    JsonAdapter<Node> jsonNodeAdapter = new Moshi.Builder().build().adapter(Node.class);
    JsonAdapter<Task> jsonTaskAdapter = new Moshi.Builder().build().adapter(Task.class);
    JsonAdapter<TaskNodeCrossRef> jsonTaskMaintenanceObjectCrossRefAdapter = new Moshi.Builder().build().adapter(TaskNodeCrossRef.class);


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
    public String nodeToJsonString(Node node){
        return jsonNodeAdapter.toJson(node);
    }

    @TypeConverter
    public Node jsonStringToNode(String string) {
        try {
            return jsonNodeAdapter.fromJson(string);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new Node();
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
    public String TaskMaintenanceObjectCrossRefToJsonString(TaskNodeCrossRef taskNodeCrossRef){
        return jsonTaskMaintenanceObjectCrossRefAdapter.toJson(taskNodeCrossRef);
    }

    @TypeConverter
    public TaskNodeCrossRef jsonStringToTaskMaintenanceObjectCrossRef(String string) {
        try {
            return jsonTaskMaintenanceObjectCrossRefAdapter.fromJson(string);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new TaskNodeCrossRef();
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