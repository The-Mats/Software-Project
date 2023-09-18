package de.navinside.restController;

import de.navinside.model.*;
import de.navinside.repository.*;
import de.navinside.restController.pojo.JobWrapper;
import de.navinside.restController.pojo.TaskNodeCrossRef;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class JobRestController {
    private static final Logger logger = LoggerFactory.getLogger(JobRestController.class);

    @Autowired
    JobRepository jobRepository;

    @Autowired
    EdgeRepository edgeRepository;

    @Autowired
    NodeRepository nodeRepository;

    @Autowired
    TaskRepository taskRepository;

    @Autowired
    JobLogRepository jobLogRepository;

    // Helper method to transform a Job into a JobWrapper as it's always the same
    private JobWrapper jobToWrapper(Job job) {
        Task task = job.getTask();
        List<TaskNodeCrossRef> taskNodeCrossRefs = new ArrayList<>();

        for (Node node : task.getNodes()) {
            taskNodeCrossRefs.add(new TaskNodeCrossRef(task.getId(), node.getId()));
        }
        return new JobWrapper(job, task, task.getLocation(), task.getNodes(), job.getJobLogs(), task.getEdges(), taskNodeCrossRefs);
    }

    // Get for all the Jobs as well as one
    @GetMapping("jobs/user/{userId}")
    public ResponseEntity<List<JobWrapper>> getJobsByUser(@PathVariable long userId) {
        List<JobWrapper> jobWrappers = new ArrayList<>();
        for (Job job : jobRepository.findByAssignedId(userId)) {
            jobWrappers.add(jobToWrapper(job));
        }
        return new ResponseEntity<>(jobWrappers, new HttpHeaders(), HttpStatus.OK);
    }

    @GetMapping("/job/{id}")
    public ResponseEntity<JobWrapper> getJobById(@PathVariable long id) {
        Optional<Job> oJob = jobRepository.findById(id);
        if (oJob.isPresent()) {
            return new ResponseEntity<>(jobToWrapper(oJob.get()),new HttpHeaders(),HttpStatus.OK);
        }
        return new ResponseEntity<>(null, new HttpHeaders(), HttpStatus.NOT_FOUND);
    }

    // Put only for single Jobs (should be sufficient
    //)
    @PutMapping("/job")
    public ResponseEntity<JobWrapper> updateJob(@RequestBody JobWrapper jobWrapper) {

        // Step 1: Get the Job and get the current job representation to check for conflicting ids
        Job jobFromApp = jobWrapper.getJob();
        Job jobOld = jobRepository.findById(jobFromApp.getId()).get(); // Id can't be changed by app and jobs can't be created there

        Map<Long, Edge> idToEdge = new HashMap<>();
        for (Edge edge : jobOld.getTask().getEdges()) {
            idToEdge.put(edge.getId(), edge);
        }

        // 1.1 Check for new Nodes
        List<Long> nodeIdsToDelete = new ArrayList<>();
        for (Node node : jobWrapper.getNodes()) {
            if (node.isNew()) {
                logger.info("We have a new Node");
                if (nodeRepository.existsById(node.getId())) {
                    nodeIdsToDelete.add(node.getId());
                    node.setId(0); // Reset id
                    node.setNew(false);
                }
            }
        }


        // 1.2 Check for Edges with conflicting Ids and give back a List with old Ids to delete in App Database
        List<Long> edgeIdsToDelete = new ArrayList<>();
        // Might be replaced with isNew
        for (Edge edge : jobWrapper.getEdges()) {
            if (idToEdge.get(edge.getId())==null) {
                // This is a new edge
                if (edgeRepository.existsById(edge.getId())) {
                    // It uses an Id that is already in use
                    edgeIdsToDelete.add(edge.getId());
                    edge.setId(0); // Reset Id
                }
            }
        }



        // 1.3 Now we still have to check if a Maintenance Object was not used (deleted for that task):

        if (jobWrapper.getTaskNodeCrossRefs().size() != jobWrapper.getNodes().size()) {
            logger.info("Node is removed from Task");
            Map<Long, Node> idToNode = new HashMap<>();
            for (Node node : jobWrapper.getNodes()) {
                idToNode.put(node.getId(), node);
            }

            for (TaskNodeCrossRef taskNodeCrossRef : jobWrapper.getTaskNodeCrossRefs()) {
                Node node = idToNode.get(taskNodeCrossRef.getNodeId());
                if (node!=null) jobWrapper.getTask().addNode(node); // Only add if taskNodeCrossRef exists
            }

        } else {
            jobWrapper.getTask().setNodes(jobWrapper.getNodes()); // Just add all Nodes to the Task
        }

        // 2 Now we save everything (Location can't change)
        nodeRepository.saveAll(jobWrapper.getNodes());
        taskRepository.save(jobWrapper.getTask());
        edgeRepository.saveAll(jobWrapper.getEdges());
        jobRepository.save(jobWrapper.getJob());
        jobLogRepository.saveAll(jobWrapper.getJobLogs());

        // 3 Now we prepare the Response

        // 3.1 For that we just refind the job and create a JobWrapper

        Job jobNew = jobRepository.findById(jobWrapper.getJob().getId()).get();

        // Maybe change this later
        HttpHeaders headers = new HttpHeaders();
        headers.add("edgesToDelete", String.join(",", edgeIdsToDelete.stream().map(Object::toString).toArray(String[]::new)));
        headers.add("nodesToDelete", String.join(",", nodeIdsToDelete.stream().map(Object::toString).toArray(String[]::new)));

        return new ResponseEntity<>(jobToWrapper(jobNew), headers, HttpStatus.OK);
    }

}
