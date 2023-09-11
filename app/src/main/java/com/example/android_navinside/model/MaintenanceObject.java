package com.example.android_navinside.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import androidx.room.ForeignKey;


@Entity(tableName = "maintenanceobject", foreignKeys = {@ForeignKey(entity = Location.class,
        parentColumns = "id",
        childColumns = "LocationId",
        onDelete = ForeignKey.CASCADE)})
public class MaintenanceObject extends Waypoint{

    private String qrURL;
    private long locationId;

    public MaintenanceObject(){
        super();
    }

    public String getQrURL() {
        return qrURL;
    }

    public void setQrURL(String qrURL) {
        this.qrURL = qrURL;
    }

    public long getLocationId() {
        return locationId;
    }

    public void setLocationId(long locationId) {
        this.locationId = locationId;
    }
}
