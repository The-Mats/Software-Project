package com.example.android_navinside.model;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Single;

@Dao
public interface JobDao {

    // Database operations for Jobs
    @Query("SELECT * FROM job WHERE id=:id LIMIT 1")
    Single<Job> findOneJobById(Long id);

    @Query("SELECT * FROM job")
    Single<List<Job>> findAllJobs();

    @Query("SELECT COUNT(*) FROM job")
    int getJobCount();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertJob(Job job);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertJobs(List<Job> jobs);

    @Delete
    Completable deleteOneJob(Job job);

    @Delete
    Completable deleteAllJobs(List<Job> jobs);

}
