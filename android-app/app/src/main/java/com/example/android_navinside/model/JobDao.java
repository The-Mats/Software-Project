package com.example.android_navinside.model;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;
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

    @Query("SELECT id FROM job WHERE needsSyncUpdate")
    Single<List<Long>> findAllJobsThatNeedsSync();

    @Query("SELECT EXISTS(SELECT * FROM job WHERE id=:id LIMIT 1)")
    boolean existsJobById(Long id);

    @Query("SELECT COUNT(*) FROM job")
    int getJobCount();

    @Query("UPDATE job SET needsSyncUpdate=:val WHERE id=:id ")
    Completable updateNeedsSyncUpdate(Long id, boolean val);

    @Query("UPDATE job SET needsSyncUpdate=:val WHERE id= (SELECT A.id FROM job A, joblog B WHERE A.id = B.jobId AND B.id =:id) ")
    Completable updateNeedsSyncUpdateByJobLogId(Long id, boolean val);

    @Query("UPDATE job SET needsSyncUpdate=:val WHERE id= (SELECT A.id FROM job A, task B WHERE A.taskId = B.id AND B.id =:id)")
    Completable updateNeedsSyncUpdateByTaskId(Long id, boolean val);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertJob(Job job);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertJobs(List<Job> jobs);

    @Update
    Completable updateJob(Job job);

    @Update
    int updateJobReturnInt(Job job);

    @Delete
    Completable deleteOneJob(Job job);

    @Delete
    Completable deleteAllJobs(List<Job> jobs);

}
