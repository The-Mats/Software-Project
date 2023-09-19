package com.example.android_navinside.network.interaction;

import com.example.android_navinside.model.*;

import java.io.Serializable;
import java.util.List;


public class JobWrapper {
    private Job job;
    private Task task;
    private Location location;
    private List<Node> nodes;
    private List<JobLog> jobLogs;
    private List<Edge> edges;
    private List<TaskNodeCrossRef> taskNodeCrossRefs;

    public JobWrapper(Job job, Task task, Location location, List<Node> nodes, List<JobLog> jobLogs, List<Edge> edges, List<TaskNodeCrossRef> taskNodeCrossRefs) {
        this.job = job;
        this.task = task;
        this.location = location;
        this.nodes = nodes;
        this.jobLogs = jobLogs;
        this.edges = edges;
        this.taskNodeCrossRefs = taskNodeCrossRefs;
    }

    public Job getJob() {
        return job;
    }

    public void setJob(Job job) {
        this.job = job;
    }

    public Task getTask() {
        return task;
    }

    public void setTask(Task task) {
        this.task = task;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public List<Node> getNodes() {
        return nodes;
    }

    public void setNodes(List<Node> nodes) {
        this.nodes = nodes;
    }

    public List<JobLog> getJobLogs() {
        return jobLogs;
    }

    public void setJobLogs(List<JobLog> jobLogs) {
        this.jobLogs = jobLogs;
    }

    public List<Edge> getEdges() {
        return edges;
    }

    public void setEdges(List<Edge> edges) {
        this.edges = edges;
    }

    public List<TaskNodeCrossRef> getTaskNodeCrossRefs() {
        return taskNodeCrossRefs;
    }

    public void setTaskNodeCrossRefs(List<TaskNodeCrossRef> taskNodeCrossRefs) {
        this.taskNodeCrossRefs = taskNodeCrossRefs;
    }
}
