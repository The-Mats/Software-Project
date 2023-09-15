package com.example.android_navinside.ui.navigation;

import com.example.android_navinside.model.Edge;
import com.example.android_navinside.model.Node;
import com.example.android_navinside.model.Task;
import com.example.android_navinside.network.job.JobRepository;
import com.example.android_navinside.network.node.NodeRepository;

import javax.inject.Inject;


public class StepWrapper {

    private Task task;

    private Edge edgeAsCurrent;
    private Node nodeAsCurrent;
    private Edge prevEdge;
    private Edge nextEdge;

    boolean isNode;

    private JobRepository jobRepository;
    private NodeRepository nodeRepository;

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
        this.nextEdge = jobRepository.findAllEdgesFromNodeIdFromDatabase(this.nodeAsCurrent.getId()).blockingGet().get(0);
    }

    public Long nextStep() {
        if (isNode) {
            edgeAsCurrent = nextEdge;
            isNode        = !isNode;
            return edgeAsCurrent.getId();
        } else {
            nodeAsCurrent = nodeRepository.findOneNodeByIdFromDatabase(edgeAsCurrent.getToNodeId()).blockingGet();
            prevEdge      = edgeAsCurrent;
            nextEdge      = jobRepository.findAllEdgesFromNodeIdFromDatabase(this.nodeAsCurrent.getId()).blockingGet().get(0);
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
            prevEdge      = jobRepository.findAllEdgesFromNodeIdFromDatabase(this.nodeAsCurrent.getId()).blockingGet().get(0);
            nextEdge      = edgeAsCurrent;
            isNode        = !isNode;
            return nodeAsCurrent.getId();
        }
    }

    public Long getNodeId() {
        return nodeAsCurrent.getId();
    }

    public boolean isCurrentNodeWaypoint() {
        return !nodeAsCurrent.getMaintenanceObject();
    }

    public String getCurrentType() {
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
}
