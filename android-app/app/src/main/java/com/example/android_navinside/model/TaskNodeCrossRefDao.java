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
public interface TaskNodeCrossRefDao {
    // Database operations for TaskNodeCrossRef

    @Query("SELECT B.* FROM tasknodecrossref A , node B WHERE A.nodeId = B.id AND A.taskId=:taskId AND B.isMaintenanceObject")
    Single<List<Node>> findAllMaintenanceObjectsByTaskId(Long taskId);

    @Query("SELECT B.* FROM tasknodecrossref A , task B WHERE A.taskId = B.id AND A.nodeId=:nodeId")
    Single<List<Task>> findAllTasksByNodeId(Long nodeId);

    @Query("SELECT B.* FROM tasknodecrossref A , node B WHERE A.nodeId = B.id AND A.taskId=:taskId AND NOT B.isMaintenanceObject")
    Single<List<Node>> findAllWaypointsByTaskId(Long taskId);

    @Query("SELECT B.* FROM tasknodecrossref A , node B WHERE A.nodeId = B.id AND A.taskId=:taskId ")
    Single<List<Node>> findAllNodesByTaskId(Long taskId);

    @Query("SELECT * FROM tasknodecrossref WHERE taskId =:taskId")
    Single<List<TaskNodeCrossRef>> findAllTaskNodeCrossrefsByTaskId(Long taskId);

    @Query("SELECT EXISTS(SELECT * FROM tasknodecrossref WHERE taskId=:taskId AND nodeId=:nodeId LIMIT 1)")
    boolean existsTaskNodeCrossRefById(Long taskId, Long nodeId);

    @Query("SELECT * FROM tasknodecrossref WHERE taskId =:taskId AND nodeID =:nodeId")
    Single<TaskNodeCrossRef> findOneTaskNodeCrossRefByTaskIdAndNodeId(Long taskId, Long nodeId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertTaskNodeCrossRef(TaskNodeCrossRef tNCR);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertTaskNodeCrossRefs(List<TaskNodeCrossRef> tNCRs);

    @Query("DELETE FROM tasknodecrossref WHERE nodeId =:nodeId AND taskId =:taskId")
    Completable deleteNodeForTask(Long taskId, Long nodeId);

    @Delete
    Completable deleteOneTaskNodeCrossRef(TaskNodeCrossRef tNCR);

    @Delete
    Completable deleteAllTaskNodeCrossRefs(List<TaskNodeCrossRef> tNCRs);
}
