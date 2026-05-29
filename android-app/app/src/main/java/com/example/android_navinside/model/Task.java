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
        onDelete = ForeignKey.CASCADE),
        @ForeignKey(entity = Node.class,
                parentColumns = "id",
                childColumns = "firstNodeId",
                onDelete = ForeignKey.CASCADE)})
public class Task implements Serializable{

    @PrimaryKey
    private Long id;
    private Date lastComplete;
    private String name;
    //private Long createdById;
    private Long locationId;

    public void setDescription(String description) {
        this.description = description;
    }

    private String description;
    @Nullable
    private Long firstNodeId;

    public Task() {
    }
    @Ignore
    public Task(Long id, Date lastComplete, String name, Long locationId, Long firstNodeId){
        this.id = id;
        this.lastComplete = lastComplete;
        this.name = name;
        //this.createdById = createdById;
        this.locationId = locationId;
        this.firstNodeId = firstNodeId;
    }

    @Ignore
    public Task(Long id, Date lastComplete, String name, Long locationId, Long firstNodeId, String description){
        this.id = id;
        this.lastComplete = lastComplete;
        this.name = name;
        //this.createdById = createdById;
        this.locationId = locationId;
        this.firstNodeId = firstNodeId;
        this.description = description;
    }

    @Override
    public boolean equals(@Nullable Object obj){
        if (this == obj){
            return true;
        }
        if (obj == null || getClass() != obj.getClass()){
            return false;
        }
        Task task = (Task) obj;
        return this.id == task.getId() && this.lastComplete.equals(task.getLastComplete()) && this.name.equals(task.getName()) && this.locationId == task.getLocationId() && this.firstNodeId == task.getFirstNodeId();
    }

    public Date getLastComplete() {
        return lastComplete;
    }

    public String getName() {
        return name;
    }
    /*
    public Long getCreatedById() {
        return createdById;

    public void setCreatedById(Long createdById) {
        this.createdById = createdById;
    }
    }*/

    public Long getLocationId() {
        return locationId;
    }

    public void setLastComplete(Date lastComplete) {
        this.lastComplete = lastComplete;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLocationId(Long locationId) {
        this.locationId = locationId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getFirstNodeId() {
        return firstNodeId;
    }

    public void setFirstNodeId(Long firstNodeId) {
        this.firstNodeId = firstNodeId;
    }

    public String getDescription() {
        return description;
    }
}
