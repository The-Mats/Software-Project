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
public interface NodeDao {
    // Database operations for Node

    @Query("SELECT * FROM node WHERE id=:id LIMIT 1 ")
    Single<Node> findOneNodeById(Long id);

    @Query("SELECT node.* FROM job JOIN task ON job.taskId = task.id JOIN node ON task.firstNodeId = node.id WHERE job.id =:id")
    Single<Node> findStartNodeByJobId(long id);

    @Query("SELECT EXISTS(SELECT * FROM node WHERE id=:id LIMIT 1)")
    boolean existsNodeById(Long id);
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertNode(Node node);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertNodes(List<Node> nodes);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertNodeReturnLong(Node node);

    @Delete
    Completable deleteOneNode(Node node);

    @Update
    Completable updateNode(Node node);

    @Delete
    Completable deleteAllNodes(List<Node> nodes);

    @Update
    int updateNodeReturnInt(Node node);

    // Database operations for MantenanceObjects
    @Query("SELECT * FROM node WHERE id=:id AND isMaintenanceObject LIMIT 1 ")
    Single<Node> findOneMaintenanceObjectById(Long id);

    @Query("SELECT * FROM node WHERE isMaintenanceObject")
    Single<List<Node>> findAllMaintenanceObject();

    // Database operations for Waypoints

    @Query("SELECT * FROM Node WHERE id=:id AND NOT isMaintenanceObject LIMIT 1 ")
    Single<Node> findOneWaypointById(Long id);

    @Query("SELECT * FROM Node WHERE NOT isMaintenanceObject")
    Single<List<Node>> findAllWaypoints();
}
