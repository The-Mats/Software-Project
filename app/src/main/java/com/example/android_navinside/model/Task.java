package com.example.android_navinside.model;


import androidx.annotation.Nullable;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

//import java.io.Serializable;
import java.util.List;

import java.util.Date;
import java.util.Map;


public class Task {

    @PrimaryKey
    private Long id;
    private Date lastComplete;
    private String name;
    
    private List<Edge> edges;
    private  Location location;
    private List<Waypoint> waypoints;

    public Task(Long id, Date lastComplete){
    }




}
