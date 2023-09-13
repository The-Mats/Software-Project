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

    @Query("SELECT * FROM waypoint WHERE id=:id LIMIT 1 ")
    Single<Waypoint> findOneWaypointById(Long id);

    @Query("SELECT * FROM waypoint")
    Single<List<Waypoint>> findAllWaypoints();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertWaypoint(Waypoint waypoint);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertWaypoints(List<Waypoint> waypoints);

    @Delete
    Completable deleteOneWaypoint(Waypoint waypoint);

    @Delete
    Completable deleteAllWaypoints(List<Waypoint> waypoints);
    
}
