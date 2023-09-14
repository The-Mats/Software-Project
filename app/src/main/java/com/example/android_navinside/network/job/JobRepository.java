package com.example.android_navinside.network.job;

import com.example.android_navinside.model.Job;
import com.example.android_navinside.network.interaction.JobWrapper;

import java.util.Date;
import java.util.List;

import javax.inject.Inject;

import okhttp3.MultipartBody;
import retrofit2.Call;
import retrofit2.http.Multipart;

public class JobRepository {
    //private final JobService jobService;

    //private String name = "haha";



    @Inject
    public JobRepository() {
        //this.jobService = jobService;
        //this.name = name;

    }
    //network
    public Call<List<Job>> getJobsByUser(long assignedToUserId) { return jobService.getJobsByUser(assignedToUserId); }
    public Call<JobWrapper> getJobById(long id) { return jobService.getJobById(id); }
    public Call<JobWrapper> updateJob(long id, JobWrapper jobwrapper) { return jobService.updateJob(id, jobwrapper);}
}
