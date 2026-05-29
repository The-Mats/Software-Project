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
public interface LocationDao {
    @Query("SELECT * FROM location WHERE id=:id LIMIT 1")
    Single<Location> findOneLocationById(Long id);

    @Query("SELECT * FROM location")
    Single<List<Location>> findAllLocations();

    @Query("SELECT COUNT(*) FROM location")
    int getLocationCount();

    @Query("SELECT * FROM location WHERE location.id =:locationId")
    Single<Location> getLocationById(Long locationId);

    @Query("SELECT EXISTS(SELECT * FROM location WHERE id=:id LIMIT 1)")
    boolean existsLocationById(Long id);


    @Update
    int updateLocationReturnInt(Location location);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertLocation(Location location);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertLocations(List<Location> locations);

    @Delete
    Completable deleteOneLocation(Location location);

    @Delete
    Completable deleteAllLocations(List<Location> locations);
}
