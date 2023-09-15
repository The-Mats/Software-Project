package com.example.android_navinside.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import androidx.room.ForeignKey;

import java.io.Serializable;

@Entity(tableName = "location")
public class Location implements Serializable {

    @PrimaryKey
    private Long id;
    private String address;

    private String name;
    //private Long createdById;

    public Location(){
    }

    @Ignore
    public Location(Long id, String address, String name){
        this.id = id;
        this.address = address;
        this.name = name;
        //this.createdById = createdById;
    }
    
    public String toString(){
        //todo
        return name;
    }
    
    public Long getId() {
        return id;
    }

    public String getAddress() {
        return address;
    }

    public String getName() {
        return name;
    }
    /*
    public Long getCreatedById() {
        return createdById;
    }*/

    public void setAddress(String address) {
        this.address = address;
    }

    public void setName(String name) {
        this.name = name;
    }
    /*
    public void setCreatedById(Long createdById) {
        this.createdById = createdById;
    }*/

    public void setId(Long id) {
        this.id = id;
    }

}
