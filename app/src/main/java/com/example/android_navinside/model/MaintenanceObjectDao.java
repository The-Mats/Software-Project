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
public interface MaintenanceObjectDao {
    
    // Database operations for MantenanceObjects
    @Query("SELECT * FROM node WHERE id=:id AND isMaintenanceObject LIMIT 1 ")
    Single<Node> findOneMaintenanceObjectById(Long id);
    
    @Query("SELECT * FROM node WHERE isMaintenanceObject")
    Single<List<Node>> findAllMaintenanceObject();
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertMaintenanceObject(Node node);
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertMaintenanceObjects(List<Node> nodes);

    @Delete
    Completable deleteOneMaintenanceObject(Node node);
    
    @Delete
    Completable deleteAllMaintenanceObjects(List<Node> nodes);
}
