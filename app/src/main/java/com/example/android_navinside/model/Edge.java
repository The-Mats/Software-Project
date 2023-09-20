package com.example.android_navinside.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity(tableName = "edge", foreignKeys = {@ForeignKey(entity = Task.class,
        parentColumns = "id",
        childColumns = "taskId",
        onDelete = ForeignKey.CASCADE),
        @ForeignKey(entity = Node.class,
                parentColumns = "id",
                childColumns =  "fromNodeId",
                onDelete = ForeignKey.CASCADE),
        @ForeignKey(entity = Node.class,
                parentColumns = "id",
                childColumns =  "toNodeId",
                onDelete = ForeignKey.CASCADE),
        @ForeignKey(entity = Image.class,
                parentColumns = "id",
                childColumns = "imageId",
                onDelete = ForeignKey.CASCADE)
})
public class Edge implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private Long id;

    private String description;
    @Nullable
    private Long imageId;

    private Long taskId;

    private Long fromNodeId;

    private Long toNodeId;

    public Edge(){

    }

    // Constructor for Edge that exists in the database
    @Ignore
    public Edge(Long id, String description, Long imageId, Long taskId, Long fromNodeId, Long toNodeId){
        this.id = id;
        this.description = description;
        this.imageId = imageId;
        this.taskId = taskId;
        this.fromNodeId = fromNodeId;
        this.toNodeId = toNodeId;
    }

    @Ignore
    public Edge(Long id, String description, byte[] image, Long taskId, Long fromNodeId, Long toNodeId){
        this.id = id;
        this.description = description;
        this.taskId = taskId;
        this.fromNodeId = fromNodeId;
        this.toNodeId = toNodeId;
    }
    // Constructor for new Edge that doesn't exist in the database
    @Ignore
    public Edge(String description, Long imageId, Long taskId, Long fromNodeId, Long toNodeId){
        this.description = description;
        this.imageId = imageId;
        this.taskId = taskId;
        this.fromNodeId = fromNodeId;
        this.toNodeId = toNodeId;
    }

    @Override
    public boolean equals(@Nullable Object obj){
        if (this == obj){
            return true;
        }
        if (obj == null || getClass() != obj.getClass()){
            return false;
        }
        Edge edge = (Edge) obj;
        return this.id == edge.getId() && this.description.equals(edge.getDescription()) && this.taskId == edge.getTaskId() && this.fromNodeId == edge.getFromNodeId() && this.toNodeId == edge.getToNodeId();
    }

    public Long getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public Long getImageId() {
        return imageId;
    }

    public Long getTaskId() {
        return taskId;
    }

    public Long getToNodeId() {
        return toNodeId;
    }

    public Long getFromNodeId() {
        return fromNodeId;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public void setFromNodeId(Long fromNodeId) {
        this.fromNodeId = fromNodeId;
    }

    public void setToNodeId(Long toNodeId) {
        this.toNodeId = toNodeId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setImageId(Long imageId) {
        this.imageId = imageId;
    }
}
