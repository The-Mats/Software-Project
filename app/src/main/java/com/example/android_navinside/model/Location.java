package com.example.android_navinside.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import androidx.room.ForeignKey;

@Entity(tableName = "location")
public class Location {

    @PrimaryKey
    private long id;
    private String address;
    private String name;
    private long createdById;

    public long getId() {
        return id;
    }

    public String getAddress() {
        return address;
    }

    public String getName() {
        return name;
    }

    public long getCreatedById() {
        return createdById;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCreatedById(long createdById) {
        this.createdById = createdById;
    }

    public void setId(long id) {
        this.id = id;
    }

}
