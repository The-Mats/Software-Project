package de.navinside.restController.pojo;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class TaskNodeCrossRef {
    // This class is used for sending the many-to-many relation to the Android-App
    private long taskId;
    private long nodeId;

    public TaskNodeCrossRef(long taskId, long maintenanceObjectId) {
        this.taskId = taskId;
        this.nodeId = maintenanceObjectId;
    }
}
