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


@Entity(tableName = "joblog", foreignKeys = {@ForeignKey(entity = MaintenanceObject.class,
        parentColumns = "id",
        childColumns = "maintenanceObjectId",
        onDelete = ForeignKey.CASCADE),
                @ForeignKey(entity = Job.class,
                            parentColumns = "id",
                            childColumns = "jobId")})
public class JobLog implements Serializable {

    @PrimaryKey
    private long id;
    private Date completed;
    private long maintenanceObjectId;

    private long jobId;

    public JobLog(){}

    @Ignore
    public JobLog(long id, Date completed, long maintenanceObjectId, long jobId){
        this.id = id;
        this.completed = completed;
        this.maintenanceObjectId = maintenanceObjectId;
        this.jobId = jobId;
    }

    public long getId() {
        return id;
    }

    public Date getCompleted() {
        return completed;
    }

    public long getMaintenanceObjectId() {
        return maintenanceObjectId;
    }

    public long getJobId() {
        return jobId;
    }
    
    public void setCompleted(Date completed) {
        this.completed = completed;
    }

    public void setMaintenanceObjectId(long maintenanceObjectId) {
        this.maintenanceObjectId = maintenanceObjectId;
    }

    public void setJobId(long jobId) {
        this.jobId = jobId;
    }

    public void setId(long id) {
        this.id = id;
    }
}
