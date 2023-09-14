package com.example.android_navinside.network.job;

import com.example.android_navinside.model.Job;

import java.util.Date;
import java.util.List;

import javax.inject.Inject;

import okhttp3.MultipartBody;
import retrofit2.Call;
import retrofit2.http.Multipart;

public class JobRepository {
    //private final JobService jobService;

    private String name = "haha";



    @Inject
    public JobRepository(String name) {
        //this.jobService = jobService;
        this.name = name;

    }
    //network
   // Call<List<Job>> getJobsByUser(long assignedToUserId) { return jobService.getJobsByUser(assignedToUserId); }
   // Call<Job> getJobById(long id) { return jobService.getJobById(id); }
   // Call<Job> updateJob(long id, Date completed) { return jobService.updateJob(id, completed); }
}
