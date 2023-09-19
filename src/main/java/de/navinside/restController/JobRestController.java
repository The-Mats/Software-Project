package de.navinside.restController;

import de.navinside.model.*;
import de.navinside.repository.*;
import de.navinside.restController.pojo.JobWrapper;
import de.navinside.restController.pojo.TaskNodeCrossRef;
import de.navinside.security.AuthService;
import jakarta.servlet.http.HttpServletRequest;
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

    private Job insertJobWrapper(JobWrapper jobWrapper, List<Long> edgeIdsToDelete, List<Long> nodeIdsToDelete, long userId) {
        // Step 1: Get the Job and get the current job representation to check for conflicting ids
        Job jobFromApp = jobWrapper.getJob();
        Job jobOld = jobRepository.findById(jobFromApp.getId()).get(); // Id can't be changed by app and jobs can't be created there

        // Check if this is a Job that was sent to the user for Editing and that it was not completed yet

        if (jobOld.getAssigned().getId() != userId && jobOld.getCompleted() == null) {
            logger.warn("User is not allowed to edit this job from the App");
            return null;
        }

        // Continue with saving the Job
        jobFromApp.setAssigned(jobOld.getAssigned()); // Add the user
        jobFromApp.getTask().setLocation(jobOld.getTask().getLocation()); // Replace the Location in case of changes from the Web (Location cant be changed by App)


        Map<Long, Edge> idToEdge = new HashMap<>();
        for (Edge edge : jobOld.getTask().getEdges()) {
            idToEdge.put(edge.getId(), edge);
        }

        // 1.1 Check for new Nodes
        for (Node node : jobWrapper.getNodes()) {
            if (node.isNewNode()) {
                logger.info("We have a new Node");
                if (nodeRepository.existsById(node.getId())) {
                    nodeIdsToDelete.add(node.getId());
                    node.setId(0); // Reset id
                    node.setNewNode(false);
                }
            }
        }

        // 1.2 Check for Edges with conflicting Ids and give back a List with old Ids to delete in App Database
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

        // 2 Now we save everything (Location can't change) (Everything is persisted without using cascading as bidirectional references aren't filled!
        nodeRepository.saveAll(jobWrapper.getNodes());
        taskRepository.save(jobWrapper.getTask());
        edgeRepository.saveAll(jobWrapper.getEdges());
        jobRepository.save(jobWrapper.getJob());
        jobLogRepository.saveAll(jobWrapper.getJobLogs());

        // 3 Now we prepare the Response

        // 3.1 For that we just refind the job and create a JobWrapper

        Job jobNew = jobRepository.findById(jobWrapper.getJob().getId()).get();

        return jobNew;
    }


    // Get all JobWrappers from a User
    @GetMapping("jobs/user/{userId}")
    public ResponseEntity<List<JobWrapper>> getJobsByUser(@PathVariable long userId) {
        List<JobWrapper> jobWrappers = new ArrayList<>();
        for (Job job : jobRepository.findByAssignedId(userId)) {
            jobWrappers.add(jobToWrapper(job));
        }
        return new ResponseEntity<>(jobWrappers, new HttpHeaders(), HttpStatus.OK);
    }

    // Get a specific JobWrapper
    @GetMapping("/job/{id}")
    public ResponseEntity<JobWrapper> getJobById(@PathVariable long id) {
        Optional<Job> oJob = jobRepository.findById(id);
        if (oJob.isPresent()) {
            return new ResponseEntity<>(jobToWrapper(oJob.get()),new HttpHeaders(),HttpStatus.OK);
        }
        return new ResponseEntity<>(null, new HttpHeaders(), HttpStatus.NOT_FOUND);
    }

    // Put for a specific JobWrapper
    @PutMapping("/job")
    public ResponseEntity<JobWrapper> updateJob(@RequestBody JobWrapper jobWrapper, HttpServletRequest request) {
        long userId = AuthService.getAccountId(AuthService.extractToken(request));
        // Create Lists
        List<Long> nodeIdsToDelete = new ArrayList<>();
        List<Long> edgeIdsToDelete = new ArrayList<>();

        Job jobNew = insertJobWrapper(jobWrapper, edgeIdsToDelete, nodeIdsToDelete, userId);

        if (jobNew == null) { // Saving not allowed
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        // Maybe change this later
        HttpHeaders headers = new HttpHeaders();
        headers.add("edgesToDelete", String.join(",", edgeIdsToDelete.stream().map(Object::toString).toArray(String[]::new)));
        headers.add("nodesToDelete", String.join(",", nodeIdsToDelete.stream().map(Object::toString).toArray(String[]::new)));

        return new ResponseEntity<>(jobToWrapper(jobNew), headers, HttpStatus.OK);
    }

    @PutMapping("/jobs")
    public ResponseEntity<List<JobWrapper>> updateJobs(@RequestBody List<JobWrapper> jobWrappers, HttpServletRequest request) {
        long userId = AuthService.getAccountId(AuthService.extractToken(request));
        // Create Lists
        List<Long> nodeIdsToDelete = new ArrayList<>();
        List<Long> edgeIdsToDelete = new ArrayList<>();
        List<JobWrapper> jobWrappersNew = new ArrayList<>();

        for (JobWrapper jobWrapper : jobWrappers) {
            Job jobNew = insertJobWrapper(jobWrapper, edgeIdsToDelete, nodeIdsToDelete, userId);

            if (jobNew == null) { // Saving not allowed
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            }
            jobWrappersNew.add(jobToWrapper(jobNew));
        }

        HttpHeaders headers = new HttpHeaders();
        headers.add("edgesToDelete", String.join(",", edgeIdsToDelete.stream().map(Object::toString).toArray(String[]::new)));
        headers.add("nodesToDelete", String.join(",", nodeIdsToDelete.stream().map(Object::toString).toArray(String[]::new)));

        return new ResponseEntity<>(jobWrappersNew, headers, HttpStatus.OK);



    }


}
