package com.example.android_navinside.model;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Single;

@Dao
public interface JobDao {

    // Database operations for Location
    @Query("SELECT * FROM location WHERE id=:id LIMIT 1")
    Single<Location> findOneLocationById(long id);
    
    @Query("SELECT * FROM location")
    Single<List<Location>> findAllLocations();

    @Query("SELECT COUNT(*) FROM location")
    int getLocationCount();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertLocation(Location location);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertLocations(List<Location> locations);

    @Delete
    Completable deleteOneLocation(Location location);

    @Delete
    Completable deleteAllLocations(List<Location> locations);


    // Database operations for Task
    @Query("SELECT * FROM task WHERE id=:id LIMIT 1")
    Single<Task> findOneTaskById(long id);

    @Query("SELECT * FROM task")
    Single<List<Task>> findAllTasks();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertTask(Task task);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertTasks(List<Task> tasks);

    @Delete
    Completable deleteOneTask(Task task);

    @Delete
    Completable deleteAllTasks(List<Task> tasks);


    // Database operations for Jobs
    @Query("SELECT * FROM job WHERE id=:id LIMIT 1")
    Single<Job> findOneJobById(long id);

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

    // Database operations for JobLogs
    @Query("SELECT * FROM joblog WHERE id=:id LIMIT 1")
    Single<JobLog> findOneJobLogById(long id);

    @Query("SELECT * FROM joblog")
    Single<List<JobLog>> findAllJobLogs();

    @Query("SELECT * FROM joblog WHERE maintenanceObjectId =:maintenanceObjectId")
    Single<List<JobLog>> findAllJobLogsByMaintenanceObjectId(long maintenanceObjectId);

    @Query("SELECT * FROM joblog WHERE jobId =:jobId")
    Single<List<JobLog>> findAllJobLogsByJobId(long jobId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertJobLog(JobLog jobLog);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertJobLogs(List<JobLog> jobLogs);

    @Delete
    Completable deleteOneJobLog(JobLog jobLog);

    @Delete
    Completable deleteAllJobLogs(List<JobLog> jobLogs);


    // Database operations for TaskMaintenanceObjectCrossRef
    //@Query("SELECT * FROM taskmaintenanceobjectcrossref WHERE taskId =:taskId LIMIT 1")
    //Single<List<MaintenanceObject>> findAllMaintenanceObjectById(long taskId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertTaskMaintenanceObjectCrossRef(TaskMaintenanceObjectCrossRef tMOCR);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertTaskMaintenanceObjectCrossRefs(List<TaskMaintenanceObjectCrossRef> tMOCRs);

    @Delete
    Completable deleteOneTaskMaintenanceObjectCrossRef(TaskMaintenanceObjectCrossRef tMOCR);

    @Delete
    Completable deleteAllTaskMaintenanceObjectCrossRefs(List<TaskMaintenanceObjectCrossRef> tMOCRs);

}
