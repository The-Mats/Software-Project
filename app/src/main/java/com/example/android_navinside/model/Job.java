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
    private long id;
    private Date completed;
    //Id from the User that is assigned to this job. In this Case should always be the logged in account.
    private long assignedToUserId;
    //The Id of the Manager account that assigned the Job to the User.
    private long assignedByManagerId;
    //Task which has the information's about the job.

    private long taskId;


    @Ignore
    private Task task; // Add this field to hold the associated Task entity

    public Job(){
    }

    @Ignore
    public Job(long id, Date completed, long assignedToUserId, long assignedByManagerId, long taskId) {
        this.id = id;
        this.completed = completed;
        this.assignedToUserId = assignedToUserId;
        this.assignedByManagerId = assignedByManagerId;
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
        return completed.equals(job.completed) && assignedToUserId == job.assignedToUserId && assignedByManagerId == job.assignedByManagerId && task.equals(job.task);
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setCompleted(Date completed) {
            this.completed = completed;
    }

    public void setAssignedToUserId(long assignedToUserId) {
        this.assignedToUserId = assignedToUserId;
    }

    public void setAssignedByManagerId(long assignedByManagerId) {
        this.assignedByManagerId = assignedByManagerId;
    }

    public void setTask(@NonNull Task task) {
        this.task = task;
    }


    public long getId() {
        return id;
    }

    public Date getCompleted() {
        return completed;
    }

    public long getAssignedToUserId() {
        return assignedToUserId;
    }

    @NonNull
    public Task getTask() {
        return task;
    }

    public long getAssignedByManagerId() {
        return assignedByManagerId;
    }

    public long getTaskId() {
        return taskId;
    }

    public void setTaskId(long taskId) {
        this.taskId = taskId;
    }
}
