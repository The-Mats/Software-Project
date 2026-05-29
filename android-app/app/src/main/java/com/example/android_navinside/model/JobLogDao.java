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
public interface JobLogDao{

    // Database operations for JobLogs
    @Query("SELECT * FROM joblog WHERE id=:id LIMIT 1")
    Single<JobLog> findOneJobLogById(Long id);

    @Query("SELECT * FROM joblog")
    Single<List<JobLog>> findAllJobLogs();

    @Query("SELECT * FROM joblog WHERE maintenanceObjectId =:maintenanceObjectId")
    Single<List<JobLog>> findAllJobLogsByMaintenanceObjectId(Long maintenanceObjectId);

    @Query("SELECT EXISTS(SELECT * FROM joblog WHERE id=:id LIMIT 1)")
    boolean existsJobLogById(Long id);
    @Query("SELECT * FROM joblog WHERE maintenanceObjectId =:maintenanceObjectId AND jobId =:jobId")
    Single<JobLog> findOneJobLogByMaintenanceObjectIdAndJobId(Long maintenanceObjectId, Long jobId);

    @Query("SELECT * FROM joblog WHERE jobId =:jobId")
    Single<List<JobLog>> findAllJobLogsByJobId(Long jobId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertJobLog(JobLog jobLog);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertJobLogs(List<JobLog> jobLogs);

    @Delete
    Completable deleteOneJobLog(JobLog jobLog);

    @Delete
    Completable deleteAllJobLogs(List<JobLog> jobLogs);

        @Update
        Completable updateJobLog(JobLog jobLog);


}