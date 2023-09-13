package com.example.android_navinside.network.job;

import com.example.android_navinside.model.Job;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;
import java.util.Date;

public interface JobService {

    @GET("/api/jobs")
    Call<List<Job>> getJobsByUser(@Query("assignedToUserId") long assignedToUserId);

    @GET("/api/jobs/{id}")
    Call<Job> getJobById(@Path("id") long id);

    @PUT("/api/jobs/{id}")
    Call<Job> updateJob(@Path("id") long id, @Query("completed") Date completed);
}
