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
public interface EdgeDao {

    // Database operations for Edges
    @Query("SELECT * FROM edge WHERE id=:id LIMIT 1 ")
    Single<Edge> findOneEdgeById(Long id);

    @Query("SELECT * FROM edge")
    Single<List<Edge>> findAllEdges();

    @Query("SELECT EXISTS(SELECT * FROM edge WHERE id=:id LIMIT 1)")
    boolean existsEdgeById(Long id);

/*        @Query("SELECT * FROM edge WHERE fromNodeId=:fromNodeId")
        Single<List<Edge>> findAllEdgesFromNodeId(Long fromNodeId);*/

    @Query("SELECT edge.* FROM job JOIN task ON job.taskId = task.id JOIN node ON task.firstNodeId = node.id JOIN edge ON edge.fromNodeId = node.id WHERE job.id =:id")
    Single<Edge> findStartEdgeByJobId(long id);

    @Query("SELECT * FROM edge WHERE fromNodeId=:fromNodeId AND taskId=:taskId")
    Single<Edge> findEdgeByFromNodeId(Long fromNodeId, Long taskId);

    @Query("SELECT * FROM edge WHERE toNodeId=:toNodeId AND taskId=:taskId")
    Single<Edge> findEdgeByToNodeId(Long toNodeId, Long taskId);

    @Query("SELECT * FROM edge WHERE taskId=:taskId")
    Single<List<Edge>> findAllEdgesFromTaskId(Long taskId);

    @Query("DELETE FROM edge WHERE id =:edgeId")
    Completable deleteEdgeById(Long edgeId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertEdge(Edge edge);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertEdges(List<Edge> edges);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertEdgeReturnLong(Edge edge);

    @Update
    Completable updateEdge(Edge edge);

    @Delete
    Completable deleteOneEdge(Edge edge);

    @Delete
    Completable deleteAllEdges(List<Edge> edges);

    @Query("SELECT * FROM edge WHERE fromNodeId=:fromNodeId")
    Single<List<Edge>> findAllEdgesFromNodeId(Long fromNodeId);
    @Query("SELECT * FROM edge WHERE taskId=:taskId")
    Single<List<Edge>> findAllEdgesByTaskId(Long taskId);
}
