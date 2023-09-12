package de.navinside.restController;

import de.navinside.model.Job;
import de.navinside.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class JobRestController {
    @Autowired
    JobRepository jobRepository;

    @GetMapping("/api/jobs/{userId}")
    public List<Job> getJobsByUser(@PathVariable Long userId) {
        return jobRepository.findByAssignedId(userId);
    }
}
