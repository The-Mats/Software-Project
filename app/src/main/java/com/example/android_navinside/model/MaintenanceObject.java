package com.example.android_navinside.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import androidx.room.ForeignKey;

import java.io.Serializable;
import java.util.Date;

@Entity(tableName = "maintenanceobject", foreignKeys = {@ForeignKey(entity = Location.class,
        parentColumns = "id",
        childColumns = "locationId",
        onDelete = ForeignKey.CASCADE)})
public class MaintenanceObject extends Waypoint implements Serializable {

    private String qrURL;
    private Date lastCompleted;
    private Long locationId;

    public MaintenanceObject(){
        super();
    }

    @Ignore
    public MaintenanceObject(String qrURL, Date lastCompleted, Long locationId, Long id, String name, byte[] image, Long taskId) {
        super(id, name, image, taskId);
        this.qrURL = qrURL;
        this.lastCompleted = lastCompleted;
        this.locationId = locationId;
    }

    public String getQrURL() {
        return qrURL;
    }

    public void setQrURL(String qrURL) {
        this.qrURL = qrURL;
    }

    public Date getLastCompleted() {
        return lastCompleted;
    }

    public void setLastCompleted(Date lastCompleted) {
        this.lastCompleted = lastCompleted;
    }

    public Long getLocationId() {
        return locationId;
    }

    public void setLocationId(Long locationId) {
        this.locationId = locationId;
    }
}
