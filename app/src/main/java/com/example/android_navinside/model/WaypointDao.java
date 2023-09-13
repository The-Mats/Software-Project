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
    @Query("SELECT * FROM location")
    Single<List<Location>> findAllLocations();
    // Database operations for Waypoints

    @Query("SELECT * FROM waypoint WHERE id=:id LIMIT 1 ")
    Single<Waypoint> findOneWaypointById(long id);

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

    // Database operations for MantenanceObjects
    @Query("SELECT * FROM maintenanceObject WHERE id=:id LIMIT 1 ")
    Single<MaintenanceObject> findOneMaintenanceObjectById(long id);

    @Query("SELECT * FROM maintenanceObject")
    Single<List<MaintenanceObject>> findAllMaintenanceObject();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertMaintenanceObject(MaintenanceObject maintenanceObject);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertMaintenanceObjects(List<MaintenanceObject> maintenanceObjects);

    @Delete
    Completable deleteOneMaintenanceObject(MaintenanceObject maintenanceObject);

    @Delete
    Completable deleteAllMaintenanceObjects(List<MaintenanceObject> maintenanceObjects);

    // Database operations for Edges
    @Query("SELECT * FROM edge WHERE id=:id LIMIT 1 ")
    Single<Edge> findOneEdgeById(long id);

    @Query("SELECT * FROM edge")
    Single<List<Edge>> findAllEdges();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertEdge(Edge edge);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertEdges(List<Edge> edges);

    @Delete
    Completable deleteOneEdge(Edge edge);

    @Delete
    Completable deleteAllEdges(List<Edge> edges);
}
