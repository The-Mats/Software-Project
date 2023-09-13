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
public interface TaskMaintenanceObjectCrossRefDao {
    // Database operations for TaskMaintenanceObjectCrossRef

    @Query("SELECT B.* FROM taskmaintenanceobjectcrossref A , maintenanceobject B WHERE A.maintenanceObjectId = B.id AND A.taskId=:taskId")
    Single<List<MaintenanceObject>> findAllMaintenanceObjectsByTaskId(Long taskId);

    @Query("SELECT B.* FROM taskmaintenanceobjectcrossref A , task B WHERE A.taskId = B.id AND A.maintenanceObjectId=:maintenanceObjectId")
    Single<List<Task>> findAllTasksByMaintenanceObjectId(Long maintenanceObjectId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertTaskMaintenanceObjectCrossRef(TaskMaintenanceObjectCrossRef tMOCR);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertTaskMaintenanceObjectCrossRefs(List<TaskMaintenanceObjectCrossRef> tMOCRs);

    @Delete
    Completable deleteOneTaskMaintenanceObjectCrossRef(TaskMaintenanceObjectCrossRef tMOCR);

    @Delete
    Completable deleteAllTaskMaintenanceObjectCrossRefs(List<TaskMaintenanceObjectCrossRef> tMOCRs);
}
