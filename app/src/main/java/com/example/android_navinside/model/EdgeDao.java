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
public interface EdgeDao {

    // Database operations for Edges
        @Query("SELECT * FROM edge WHERE id=:id LIMIT 1 ")
        Single<Edge> findOneEdgeById(Long id);

        @Query("SELECT * FROM edge")
        Single<List<Edge>> findAllEdges();

        @Query("SELECT * FROM edge WHERE fromWaypointId=:fromWaypointId")
        Single<List<Edge>> findAllEdgesFromWaypointId(Long fromWaypointId);

        @Query("SELECT * FROM edge WHERE taskId=:taskId")
        Single<List<Edge>> findAllEdgesFromTaskId(Long taskId);

        @Insert(onConflict = OnConflictStrategy.REPLACE)
        Completable insertEdge(Edge edge);

        @Insert(onConflict = OnConflictStrategy.REPLACE)
        Completable insertEdges(List<Edge> edges);

        @Delete
        Completable deleteOneEdge(Edge edge);

        @Delete
        Completable deleteAllEdges(List<Edge> edges);
}
