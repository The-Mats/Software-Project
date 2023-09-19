package com.example.android_navinside.model;

import androidx.room.Dao;
import androidx.room.Query;

import io.reactivex.rxjava3.core.Single;

@Dao
public interface ImageDao {

    @Query("SELECT * FROM image WHERE id=:id LIMIT 1")
    Single<Image> findOneImageById(Long id);
}

