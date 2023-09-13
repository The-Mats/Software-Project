package com.example.android_navinside.model;

import androidx.annotation.Nullable;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.io.Serializable;
import java.util.List;

@Entity(tableName ="taskmaintenanceobjectcrossref",primaryKeys = {"taskId", "maintenanceObjectId"}, foreignKeys = {
        @ForeignKey(entity = Task.class,
        parentColumns = "id",
        childColumns = "taskId",
        onDelete = ForeignKey.CASCADE),
        @ForeignKey(entity = MaintenanceObject.class,
        parentColumns = "id",
        childColumns = "maintenanceObjectId",
        onDelete = ForeignKey.CASCADE)})
public class TaskMaintenanceObjectCrossRef implements Serializable{
    private long taskId;
    private long maintenanceObjectId;

    public TaskMaintenanceObjectCrossRef() {
    }

    @Ignore
    public TaskMaintenanceObjectCrossRef(long taskId, long maintenanceObjectId) {
        this.taskId = taskId;
        this.maintenanceObjectId = maintenanceObjectId;
    }

    public long getTaskId() {
        return taskId;
    }

    public void setTaskId(long taskId) {
        this.taskId = taskId;
    }

    public long getMaintenanceObjectId() {
        return maintenanceObjectId;
    }

    public void setMaintenanceObjectId(long maintenanceObjectId) {
        this.maintenanceObjectId = maintenanceObjectId;
    }
}
