package com.example.android_navinside.model;


import androidx.annotation.Nullable;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.io.Serializable;
import java.util.List;

import java.util.Date;

@Entity(tableName = "task")
public class Task {

    @PrimaryKey
    private long id;
    private Date lastComplete;
    private String name;
    
    private List<Edge> edges;

    private List<Waypoint> waypoints;

    public Task() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

}
