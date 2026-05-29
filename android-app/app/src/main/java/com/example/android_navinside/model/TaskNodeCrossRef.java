package com.example.android_navinside.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;

import java.io.Serializable;

@Entity(tableName ="tasknodecrossref",primaryKeys = {"taskId", "nodeId"}, foreignKeys = {
        @ForeignKey(entity = Task.class,
                parentColumns = "id",
                childColumns = "taskId",
                onDelete = ForeignKey.CASCADE),
        @ForeignKey(entity = Node.class,
                parentColumns = "id",
                childColumns = "nodeId",
                onDelete = ForeignKey.CASCADE)})

public class TaskNodeCrossRef implements Serializable{
    @NonNull
    private Long taskId;
    @NonNull
    private Long nodeId;

    public TaskNodeCrossRef() {
    }

    @Ignore
    public TaskNodeCrossRef(Long taskId, Long nodeId) {
        this.taskId = taskId;
        this.nodeId = nodeId;
    }

    @Override
    public boolean equals(@Nullable Object obj){
        if (this == obj){
            return true;
        }
        if (obj == null || getClass() != obj.getClass()){
            return false;
        }
        TaskNodeCrossRef tNCR = (TaskNodeCrossRef) obj;
        return this.nodeId == tNCR.getNodeId() && this.taskId == tNCR.getTaskId();
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public Long getNodeId() {
        return nodeId;
    }

    public void setNodeId(Long nodeId) {
        this.nodeId = nodeId;
    }
}
