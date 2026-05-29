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


@Entity(tableName = "joblog", foreignKeys = {@ForeignKey(entity = Node.class,
        parentColumns = "id",
        childColumns = "maintenanceObjectId",
        onDelete = ForeignKey.CASCADE),
        @ForeignKey(entity = Job.class,
                parentColumns = "id",
                childColumns = "jobId")})
public class JobLog implements Serializable {

    @PrimaryKey
    private Long id;

    private Date completed;

    private Long maintenanceObjectId;

    private Long jobId;

    public JobLog(){}

    @Ignore
    public JobLog(Long id, Date completed, Long maintenanceObjectId, Long jobId){
        this.id = id;
        this.completed = completed;
        this.maintenanceObjectId = maintenanceObjectId;
        this.jobId = jobId;
    }

    @Override
    public boolean equals(@Nullable Object obj){
        if (this == obj){
            return true;
        }
        if (obj == null || getClass() != obj.getClass()){
            return false;
        }
        JobLog jobLog = (JobLog) obj;
        return this.id == jobLog.getId() && this.completed.equals(jobLog.getCompleted()) && this.maintenanceObjectId == jobLog.getMaintenanceObjectId() && this.jobId == jobLog.getJobId();
    }

    public Long getId() {
        return id;
    }

    public Date getCompleted() {
        return completed;
    }

    public Long getMaintenanceObjectId() {
        return maintenanceObjectId;
    }

    public Long getJobId() {
        return jobId;
    }

    public void setCompleted(Date completed) {
        this.completed = completed;
    }

    public void setMaintenanceObjectId(Long maintenanceObjectId) {
        this.maintenanceObjectId = maintenanceObjectId;
    }

    public void setJobId(Long jobId) {
        this.jobId = jobId;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
