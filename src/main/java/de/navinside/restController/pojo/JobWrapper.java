package de.navinside.restController.pojo;

import de.navinside.model.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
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
    public JobWrapper() {}
}
