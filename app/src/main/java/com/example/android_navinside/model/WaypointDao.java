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
public interface WaypointDao {
    // Database operations for Waypoints

    @Query("SELECT * FROM Node WHERE id=:id AND NOT isMaintenanceObject LIMIT 1 ")
    Single<Node> findOneWaypointById(Long id);

    @Query("SELECT * FROM Node WHERE id=:id LIMIT 1 ")
    Single<Node> findOneNodeById(Long id);

    @Query("SELECT * FROM Node WHERE NOT isMaintenanceObject")
    Single<List<Node>> findAllWaypoints();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertWaypoint(Node node);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertWaypoints(List<Node> nodes);

    @Delete
    Completable deleteOneWaypoint(Node node);

    @Delete
    Completable deleteAllWaypoints(List<Node> nodes);
    
}
