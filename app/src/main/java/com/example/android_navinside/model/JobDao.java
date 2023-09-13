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
public interface JobDao {

    // Database operations for Location
    @Query("SELECT * FROM location WHERE id=:id LIMIT 1")
    Single<Location> findOneLocationById(long id);

    @Query("SELECT COUNT(*) FROM location")
    int getLocationCount();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertLocation(Location location);

    @Delete
    Completable deleteOneLocation(Location location);
}
