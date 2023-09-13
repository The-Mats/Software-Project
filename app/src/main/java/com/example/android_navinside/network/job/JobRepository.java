package com.example.android_navinside.network.job;

import com.example.android_navinside.model.Job;
<<<<<<< 33bf8039ead47a8d1aca08b0bee1aff63730ad59

=======
import com.example.android_navinside.network.waypoint.WaypointService;
>>>>>>> 23a96f54df3c48e8b36cea93a1e0e3467d6f92a4

import java.util.Date;
import java.util.List;

import javax.inject.Inject;

import retrofit2.Call;

public class JobRepository {
    private final JobService jobService;


    @Inject
    public JobRepository(JobService jobService) {
        this.jobService = jobService;

    }


    //network
    Call<List<Job>> getJobsByUser(long assignedToUserId) { return jobService.getJobsByUser(assignedToUserId); }
    Call<Job> getJobById(long id) { return jobService.getJobById(id); }
    Call<Job> updateJob(long id, Date completed) { return jobService.updateJob(id, completed); }
}
