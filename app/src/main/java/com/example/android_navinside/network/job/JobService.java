package com.example.android_navinside.network.job;

import com.example.android_navinside.model.Job;
import com.example.android_navinside.network.interaction.JobWrapper;

import java.util.List;

import okhttp3.MultipartBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.Streaming;

import java.util.Date;

public interface JobService {

    @Streaming
    @GET("/api/jobs/user/{id}")
    Call<List<Job>> getJobsByUser(@Query("assignedToUserId") long assignedToUserId);
    @Streaming
    @GET("/api/jobs/{id}")
    Call<JobWrapper> getJobById(@Path("id") long id);

    //@Multipart
    @PUT("/api/jobs/{id}")
    Call<JobWrapper> updateJob(@Path("id") long id, @Body JobWrapper jobWrapper);

    @PUT("/api/jobs/")
    Call<List<JobWrapper>> updateJobs(@Body List<JobWrapper> jobs);
}
