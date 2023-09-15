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
    private Long id;
    private String description;
    private byte[] image;
    private Long taskId;
    private Long fromWaypointId;
    private Long toWaypointId;

    public Edge(){

    }

    @Ignore
    public Edge(Long id, String description, byte[] image, Long taskId, Long fromWaypointId, Long toWaypointId){
        this.id = id;
        this.description = description;
        this.image = image;
        this.taskId = taskId;
        this.fromWaypointId = fromWaypointId;
        this.toWaypointId = toWaypointId;
    }

    public Long getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public byte[] getImage() {
        return image;
    }

    public Long getTaskId() {
        return taskId;
    }

    public Long getToWaypointId() {
        return toWaypointId;
    }

    public Long getFromWaypointId() {
        return fromWaypointId;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public void setFromWaypointId(Long fromWaypointId) {
        this.fromWaypointId = fromWaypointId;
    }

    public void setToWaypointId(Long toWaypointId) {
        this.toWaypointId = toWaypointId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }
}
