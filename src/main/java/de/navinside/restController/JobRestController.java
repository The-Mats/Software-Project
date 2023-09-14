package de.navinside.restController;

import de.navinside.model.Job;
import de.navinside.model.Node;
import de.navinside.model.Task;
import de.navinside.repository.JobRepository;
import de.navinside.repository.NodeRepository;
import de.navinside.repository.TaskRepository;
import de.navinside.restController.pojo.JobWrapper;
import de.navinside.restController.pojo.TaskNodeCrossRef;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/jobs")
public class JobRestController {
    @Autowired
    JobRepository jobRepository;


    @PutMapping("/{id}")
    public ResponseEntity<Void> updateJob(@PathVariable long id, @RequestBody JobWrapper jobWrapper){
        System.out.println(jobWrapper.getJob().getTask().getName());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public JobWrapper getJob(@PathVariable long id) {
        Optional<Job> oJob = jobRepository.findById(id);
        if (oJob.isPresent()) {
            Job job = oJob.get();
            Task task = job.getTask();
            List<TaskNodeCrossRef> taskNodeCrossRefs = new ArrayList<>();

            for (Node node : task.getNodes()) {
                System.out.println("Jo");
                taskNodeCrossRefs.add(new TaskNodeCrossRef(task.getId(), node.getId()));
            }
            return new JobWrapper(job, task, task.getLocation(), task.getNodes(), job.getJobLogs(), task.getEdges(), taskNodeCrossRefs);
        }
        return null;
    }
}
