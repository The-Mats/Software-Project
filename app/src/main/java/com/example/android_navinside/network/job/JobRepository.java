package com.example.android_navinside.network.job;

import com.example.android_navinside.model.Job;
import com.example.android_navinside.model.JobLog;
import com.example.android_navinside.model.Location;
import com.example.android_navinside.model.Task;
import com.example.android_navinside.network.interaction.JobWrapper;
import com.example.android_navinside.persistence.MobileDatabase;

import java.util.Date;
import java.util.List;

import javax.inject.Inject;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Single;
import okhttp3.MultipartBody;
import retrofit2.Call;
import retrofit2.http.Multipart;

public class JobRepository {

    private final JobService jobService;
    private final MobileDatabase mobileDatabase;


    @Inject
    public JobRepository(JobService jobService, MobileDatabase mobileDatabase) {
        this.jobService = jobService;
        this.mobileDatabase = mobileDatabase;
    }
    //network
    public Call<List<Job>> getJobsByUser(long assignedToUserId) { return jobService.getJobsByUser(assignedToUserId); }
    public Call<JobWrapper> getJobById(long id) { return jobService.getJobById(id); }
    public Call<JobWrapper> updateJob(long id, JobWrapper jobwrapper) { return jobService.updateJob(id, jobwrapper);}

    //Database operations
    // For locations
    public Single<Location> findOneLocationByIdFromDatabase(long id){
        return this.mobileDatabase.getLocationDao().findOneLocationById(id);
    }

    // For Jobs
    public Single<List<Job>> findAllJobsFromDatabase(){
        return this.mobileDatabase.getJobDao().findAllJobs();
    }
    public Single<Job> findJobByIdFromDatabase(long id){
        return this.mobileDatabase.getJobDao().findOneJobById(id);
    }


    public Completable updateJobInDatabase(Job job){
        job.setNeedsSyncUpdate(true);
        return this.mobileDatabase.getJobDao().updateJob(job);
    }

    // For Tasks
    public Single<Task> findOneTaskByIdFromDatabase(long id){
        return this.mobileDatabase.getTaskDao().findOneTaskById(id);
    }

    // For Joblog
    public Completable insertJobLogIntoDatabase(JobLog joblog){
        return this.mobileDatabase.getJobLogDao().insertJobLog(joblog);
    }


}
