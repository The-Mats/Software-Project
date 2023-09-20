package com.example.android_navinside.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import androidx.room.ForeignKey;

import java.io.Serializable;
import java.util.List;

import java.util.Objects;
import java.util.Date;

@Entity(tableName = "job", foreignKeys = {@ForeignKey(entity = Task.class,
        parentColumns = "id",
        childColumns = "taskId",
        onDelete = ForeignKey.CASCADE)})
public class Job implements Serializable{
    @PrimaryKey
    private Long id;
    private Date completed;
    //Id from the User that is assigned to this job. In this Case should always be the logged in account.
    //private Long assignedToUserId;
    //The Id of the Manager account that assigned the Job to the User.
    //private Long assignedByManagerId;

    //Task which has the information's about the job.

    private Long taskId;

    private boolean needsSyncUpdate = false;

    public Job(){
    }

    @Ignore
    public Job(Long id,Date completed, Long taskId) {
        this.id = id;
        this.completed = completed;
        //this.assignedToUserId = assignedToUserId;
        //this.assignedByManagerId = assignedByManagerId;
        this.taskId = taskId;
    }

    @NonNull
    @Override
    // return the name of the Task + the Id Lms8 3212
    public String toString() {
        //ToDo
        return "";
    }

    @Override
    public boolean equals(@Nullable Object obj){
        if (this == obj){
            return true;
        }
        if (obj == null || getClass() != obj.getClass()){
            return false;
        }
        Job job = (Job) obj;
        return this.id == job.getId() && this.completed.equals(job.completed) && this.taskId == job.taskId && this.needsSyncUpdate == job.needsSyncUpdate;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCompleted(Date completed) {
        this.completed = completed;
    }

    /*
    public void setAssignedToUserId(Long assignedToUserId) {
        this.assignedToUserId = assignedToUserId;
    }

    public void setAssignedByManagerId(Long assignedByManagerId) {
        this.assignedByManagerId = assignedByManagerId;
    }*/

    public Long getId() {
        return id;
    }

    public Date getCompleted() {
        return completed;
    }

    /*
    public Long getAssignedToUserId() {
        return assignedToUserId;
    }

    public Long getAssignedByManagerId() {
        return assignedByManagerId;
    }*/

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public boolean getNeedsSyncUpdate() {
        return needsSyncUpdate;
    }

    public void setNeedsSyncUpdate(boolean needsSyncUpdate) {
        this.needsSyncUpdate = needsSyncUpdate;
    }
}
