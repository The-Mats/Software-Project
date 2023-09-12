package com.example.android_navinside.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import androidx.room.ForeignKey;

import java.io.Serializable;

@Entity(tableName = "edge", foreignKeys = {@ForeignKey(entity = Task.class,
        parentColumns = "id",
        childColumns = "taskId",
        onDelete = ForeignKey.CASCADE),
        @ForeignKey(entity = Waypoint.class,
        parentColumns = "id",
        childColumns =  "fromWaypointId",
        onDelete = ForeignKey.CASCADE),
        @ForeignKey(entity = Waypoint.class,
                parentColumns = "id",
                childColumns =  "toWaypointId",
                onDelete = ForeignKey.CASCADE)
        })
public class Edge implements Serializable {

    @PrimaryKey
    private long id;
    private String description;
    private byte[] image;
    private long taskId;
    private long fromWaypointId;
    private long toWaypointId;

    public Edge(){

    }

    @Ignore
    public Edge(long id, String description, byte[] image, long taskId, long fromWaypointId, long toWaypointId){
        this.id = id;
        this.description = description;
        this.image = image;
        this.taskId = taskId;
        this.fromWaypointId = fromWaypointId;
        this.toWaypointId = toWaypointId;
    }

    public long getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public byte[] getImage() {
        return image;
    }

    public long getTaskId() {
        return taskId;
    }

    public long getToWaypointId() {
        return toWaypointId;
    }

    public long getFromWaypointId() {
        return fromWaypointId;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setTaskId(long taskId) {
        this.taskId = taskId;
    }

    public void setFromWaypointId(long fromWaypointId) {
        this.fromWaypointId = fromWaypointId;
    }

    public void setToWaypointId(long toWaypointId) {
        this.toWaypointId = toWaypointId;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }
}
