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
    @Query("SELECT * FROM maintenanceObject WHERE id=:id LIMIT 1 ")
    Single<MaintenanceObject> findOneMaintenanceObjectById(Long id);
    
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
}
