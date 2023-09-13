package com.example.android_navinside.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import androidx.room.ForeignKey;

import java.io.Serializable;


@Entity(tableName = "waypoint", foreignKeys = {@ForeignKey(entity = Task.class,
        parentColumns = "id",
        childColumns = "taskId",
        onDelete = ForeignKey.CASCADE)})
public class Waypoint implements Serializable {

    @PrimaryKey
    private long id;
    private String name;

    private byte[] image;

    private long taskId;

    public Waypoint(){}

    @Ignore
    public Waypoint(long id, String name, byte[] image, long taskId ){
        this.id = id;
        this.name = name;
        this.image = image;
        this.taskId = taskId;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public byte[] getImage() {
        return image;
    }

    public long getTaskId() {
        return taskId;
    }

    public void setTaskId(long taskId) {
        this.taskId = taskId;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }
}
