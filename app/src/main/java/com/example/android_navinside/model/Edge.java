package com.example.android_navinside.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import androidx.room.ForeignKey;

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
public class Edge {

    @PrimaryKey
    private long id;
    private String description;
    private byte[] image;
    private long taskId;
    private long fromWaypointId;
    private long toWaypointId;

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
