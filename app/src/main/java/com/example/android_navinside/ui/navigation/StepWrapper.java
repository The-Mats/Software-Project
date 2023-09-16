package com.example.android_navinside.ui.navigation;

import android.util.Log;

import com.example.android_navinside.model.Edge;
import com.example.android_navinside.model.Job;
import com.example.android_navinside.model.JobLog;
import com.example.android_navinside.model.Node;
import com.example.android_navinside.model.Task;
import com.example.android_navinside.network.job.JobRepository;
import com.example.android_navinside.network.node.NodeRepository;


import java.util.Date;
import java.sql.Timestamp;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.inject.Inject;

import io.reactivex.rxjava3.schedulers.Schedulers;


public class StepWrapper {

    private Task task;
    private Job job;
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
        ExecutorService executor = Executors.newSingleThreadExecutor();
        executor.execute(()-> {
            this.task = jobRepository.findOneTaskByIdFromDatabase(taskId).blockingGet();
            this.nodeAsCurrent = nodeRepository.findOneNodeByIdFromDatabase(task.getFirstNodeId()).blockingGet();
            Log.d("StepWrapper", "hier komm ich hin");
            this.isNode = true;
            // TODO Find ONE Edge By FromNodeID and taskId
            this.nextEdge = jobRepository.findEdgeByFromNodeIdFromDatabase(this.nodeAsCurrent.getId(), this.task.getId()).blockingGet();

        });
        executor.shutdown();

    }
    public void setJob(Long jobId) {
        this.job = jobRepository.findJobByIdFromDatabase(jobId).blockingGet();
    }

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
    public String provideTaskName() {return task.getName();}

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

            JobLog jobLog = jobRepository.findOneJobLogByMaintenanceObjectIdAndJobIdFromDatabase(nodeAsCurrent.getId(), job.getId()).blockingGet();
            jobLog.setCompleted(date);
            jobRepository.updateJobLogInDatabase(jobLog).
                    subscribeOn(Schedulers.io()).
                    subscribe();
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e);
        }
    }


    public void setJobCompleted() {
        setMaintenanceObjectDate();
        Timestamp ts = new Timestamp(System.currentTimeMillis());
        Date date    = ts;
        job.setCompleted(date);
        jobRepository.updateJobInDatabase(this.job).
                subscribeOn(Schedulers.io()).
                subscribe();
        task.setLastComplete(date);
        jobRepository.updateTaskInDatabase(this.task).
                subscribeOn(Schedulers.io()).
                subscribe();
    }
}
