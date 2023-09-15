package com.example.android_navinside.ui.navigation;

import com.example.android_navinside.model.Edge;
import com.example.android_navinside.model.JobLog;
import com.example.android_navinside.model.Node;
import com.example.android_navinside.model.Task;
import com.example.android_navinside.network.job.JobRepository;
import com.example.android_navinside.network.node.NodeRepository;


import java.util.Date;
import java.sql.Timestamp;
import javax.inject.Inject;

import io.reactivex.rxjava3.schedulers.Schedulers;


public class StepWrapper {

    private Task task;

    private Edge edgeAsCurrent;
    private Node nodeAsCurrent;
    private Edge prevEdge;
    private Edge nextEdge;

    boolean isNode;

    private JobRepository jobRepository;
    private NodeRepository nodeRepository;
    private Long jobId;

    @Inject
    public StepWrapper(JobRepository jobRepository, NodeRepository nodeRepository) {
        this.jobRepository = jobRepository;
        this.nodeRepository = nodeRepository;
    }

    public void setTask(Long taskId) {
        this.task = jobRepository.findOneTaskByIdFromDatabase(taskId).blockingGet();
        this.nodeAsCurrent = nodeRepository.findOneNodeByIdFromDatabase(task.getFirstNodeId()).blockingGet();
        this.isNode = true;
        // TODO Find ONE Edge By FromNodeID and taskId
        this.nextEdge = jobRepository.findEdgeByFromNodeIdFromDatabase(this.nodeAsCurrent.getId(), this.task.getId()).blockingGet();
    }
    public void setJob(Long jobId) { this.jobId = jobId; }

    public Long nextStep() {
        if (isNode) {
            edgeAsCurrent = nextEdge;
            isNode        = !isNode;
            return edgeAsCurrent.getId();
        } else {
            nodeAsCurrent = nodeRepository.findOneNodeByIdFromDatabase(edgeAsCurrent.getToNodeId()).blockingGet();
            prevEdge      = edgeAsCurrent;
            nextEdge      = jobRepository.findEdgeByFromNodeIdFromDatabase(this.nodeAsCurrent.getId(), this.task.getId()).blockingGet();
            isNode        = !isNode;
            return nodeAsCurrent.getId();
        }
    }
    public Long previousStep() {
        if (isNode) {
            edgeAsCurrent = prevEdge;
            isNode        = !isNode;
            return edgeAsCurrent.getId();
        } else {
            nodeAsCurrent = nodeRepository.findOneNodeByIdFromDatabase(edgeAsCurrent.getFromNodeId()).blockingGet();
            prevEdge      = jobRepository.findEdgeByToNodeIdFromDatabase(this.nodeAsCurrent.getId(), this.task.getId()).blockingGet();
            nextEdge      = edgeAsCurrent;
            isNode        = !isNode;
            return nodeAsCurrent.getId();
        }
    }

    public byte[] providePicture() {
        if(isNode) {
            return nodeAsCurrent.getImage();
        } else {
            return edgeAsCurrent.getImage();
        }
    }

    public String provideDescription() {
        if(isNode) {
            return nodeAsCurrent.getDescription();
        } else {
            return edgeAsCurrent.getDescription();
        }
    }
    public Long provideNodeId() {
        return nodeAsCurrent.getId();
    }
    public String provideName() {
        return nodeAsCurrent.getName();
    }

    public boolean isCurrentNodeWaypoint() {
        return !nodeAsCurrent.getMaintenanceObject();
    }

    public String provideCurrentType() {
        if (isNode) {
            if(isCurrentNodeWaypoint()) {
                return "Waypoint";
            } else {
                return "Maintenance";
            }
        } else {
            return "Edge";
        }
    }

    public void setMaintenanceObjectDate() {
        try {
            Timestamp ts = new Timestamp(System.currentTimeMillis());
            Date date    = ts;
            this.nodeAsCurrent.setLastCompleted(date);
            nodeRepository.UpdateNodeInDatabase(nodeAsCurrent, task.getId()).
                subscribeOn(Schedulers.io()).
                subscribe();
            JobLog jobLog = jobRepository.findOneJobLogByMaintenanceObjectIdAndJobIdFromDatabase(nodeAsCurrent.getId(), jobId).blockingGet();
            jobLog.setCompleted(date);
            jobRepository.Upda(nodeAsCurrent, task.getId()).
                    subscribeOn(Schedulers.io()).
                    subscribe();
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e);
        }
    }


}
