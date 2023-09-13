package com.example.android_navinside.model;

import androidx.annotation.NonNull;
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
    @NonNull
    private Long taskId;
    @NonNull
    private Long maintenanceObjectId;

    public TaskMaintenanceObjectCrossRef() {
    }

    @Ignore
    public TaskMaintenanceObjectCrossRef(Long taskId, Long maintenanceObjectId) {
        this.taskId = taskId;
        this.maintenanceObjectId = maintenanceObjectId;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public Long getMaintenanceObjectId() {
        return maintenanceObjectId;
    }

    public void setMaintenanceObjectId(Long maintenanceObjectId) {
        this.maintenanceObjectId = maintenanceObjectId;
    }
}
