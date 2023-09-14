package de.navinside.restController;

import de.navinside.model.Job;
import de.navinside.model.Node;
import de.navinside.model.Task;
import de.navinside.repository.JobRepository;
import de.navinside.restController.pojo.JobWrapper;
import de.navinside.restController.pojo.TaskNodeCrossRef;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/jobs")
public class JobRestController {
    @Autowired
    JobRepository jobRepository;

    // Helper method to transform a Job into a JobWrapper as it's always the same
    private JobWrapper jobToWrapper(Job job) {
        Task task = job.getTask();
        List<TaskNodeCrossRef> taskNodeCrossRefs = new ArrayList<>();

        for (Node node : task.getNodes()) {
            System.out.println("Jo");
            taskNodeCrossRefs.add(new TaskNodeCrossRef(task.getId(), node.getId()));
        }
        return new JobWrapper(job, task, task.getLocation(), task.getNodes(), job.getJobLogs(), task.getEdges(), taskNodeCrossRefs);
    }

    // Get for all the Jobs as well as one
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<JobWrapper>> getJobsByUser(@PathVariable long userId) {
        List<JobWrapper> jobWrappers = new ArrayList<>();
        for (Job job : jobRepository.findByAssignedId(userId)) {
            jobWrappers.add(jobToWrapper(job));
        }
        return new ResponseEntity<>(jobWrappers, new HttpHeaders(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobWrapper> getJobById(@PathVariable long id) {
        Optional<Job> oJob = jobRepository.findById(id);
        if (oJob.isPresent()) {
            return new ResponseEntity<>(jobToWrapper(oJob.get()),new HttpHeaders(),HttpStatus.OK);
        }
        return new ResponseEntity<>(null, new HttpHeaders(), HttpStatus.NOT_FOUND);
    }

    // Put and Delete only for single Jobs (should be sufficient)
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateJob(@PathVariable long id, @RequestBody JobWrapper jobWrapper){
        // Testing needed here: Probably insert all Objects after another
        return ResponseEntity.noContent().build();
    }

    // Is that even allowed?
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJob(@PathVariable long id) {
        jobRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
