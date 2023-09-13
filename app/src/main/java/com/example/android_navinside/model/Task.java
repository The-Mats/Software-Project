package com.example.android_navinside.model;


import androidx.annotation.Nullable;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.io.Serializable;
import java.util.List;

import java.util.Date;


@Entity(tableName = "task", foreignKeys = {@ForeignKey(entity = Location.class,
        parentColumns = "id",
        childColumns = "locationId",
        onDelete = ForeignKey.CASCADE)})
public class Task implements Serializable{

    @PrimaryKey
    private long id;
    private Date lastComplete;
    private String name;
    //private long createdById;
    private long locationId;
    private long firstWaypointId;

    public Task() {
    }
    @Ignore
    public Task(long id, Date lastComplete, String name, long locationId){
        this.id = id;
        this.lastComplete = lastComplete;
        this.name = name;
        //this.createdById = createdById;
        this.locationId = locationId;
    }
    
    public Date getLastComplete() {
        return lastComplete;
    }

    public String getName() {
        return name;
    }
    /*
    public long getCreatedById() {
        return createdById;
        
    public void setCreatedById(long createdById) {
        this.createdById = createdById;
    }
    }*/

    public long getLocationId() {
        return locationId;
    }
    
    public void setLastComplete(Date lastComplete) {
        this.lastComplete = lastComplete;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLocationId(long locationId) {
        this.locationId = locationId;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getFirstWaypointId() {
        return firstWaypointId;
    }

    public void setFirstWaypointId(long firstWaypointId) {
        this.firstWaypointId = firstWaypointId;
    }
}
