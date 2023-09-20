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
public interface TaskDao {
    // Database operations for Task
    @Query("SELECT * FROM task WHERE id=:id LIMIT 1")
    Single<Task> findOneTaskById(Long id);

    @Query("SELECT * FROM task")
    Single<List<Task>> findAllTasks();

    @Query("SELECT task.* FROM job JOIN task ON job.taskId = task.id WHERE job.id=:id ")
    Single<Task> findOneTaskByJobId(long id);

    @Query("SELECT EXISTS(SELECT * FROM task WHERE id=:id LIMIT 1)")
    boolean existsTaskById(Long id);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertTask(Task task);

    @Update
    Completable updateTask(Task task);

    @Update
    int updateTaskReturnInt(Task task);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertTasks(List<Task> tasks);

    @Delete
    Completable deleteOneTask(Task task);

    @Delete
    Completable deleteAllTasks(List<Task> tasks);
}
