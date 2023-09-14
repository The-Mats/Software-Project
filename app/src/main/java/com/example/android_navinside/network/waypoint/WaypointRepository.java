package com.example.android_navinside.network.waypoint;

import com.example.android_navinside.model.Node;
import com.example.android_navinside.model.TaskNodeCrossRef;
import com.example.android_navinside.persistence.MobileDatabase;

import java.util.List;

import javax.inject.Inject;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Single;
import retrofit2.Call;

public class WaypointRepository {
    private final WaypointService waypointService;

    private final MobileDatabase mobileDatabase;

    @Inject
    public WaypointRepository(WaypointService waypointService, MobileDatabase mobileDatabase) {
        this.waypointService = waypointService;
        this.mobileDatabase = mobileDatabase;
    }
    //network
    Call<Node> createWaypoint(Node node) { return waypointService.createWaypoint(node); }
    Call<Node> updateWaypoint(long id, byte[] image, String name) { return waypointService.updateWaypoint(id, image, name); }
    Call<Node> deleteWaypoint(long id) { return waypointService.deleteWaypoint(id); }

    //Database operations

    // Database operations for Waypoints
    public Single<Node> findOneWaypointByIdFromDatabase(Long id){
        return this.mobileDatabase.getWaypointDao().findOneWaypointById(id);
    }

    public Single<Node> findOneNodeByIdFromDatabase(Long id){
        return this.mobileDatabase.getWaypointDao().findOneNodeById(id);
    }

    public Completable insertNodeIntoDatabase(Node node, Long taskId){
        Completable c1 = this.mobileDatabase.getJobDao().updateNeedsSyncUpdateByTaskId(taskId,true);
        Completable c2 = this.mobileDatabase.getWaypointDao().insertWaypoint(node);
        Completable c3 = this.mobileDatabase.getTaskNodeCrossRefDao().insertTaskNodeCrossRef(new TaskNodeCrossRef(taskId, node.getId()));
        return Completable.mergeArray(c1,c2,c3);
    }
    /*
    public Completable UpdateNodeInDatabase(Node node){
        // Hier müssen alle syncs für die Tasks gesetzt werden
        Completable c1 = this.mobileDatabase.getJobDao().updateNeedsSyncUpdateByTaskId(taskId,true);
        Completable c2 = this.mobileDatabase.getWaypointDao().insertWaypoint(node);
        return Completable.mergeArray(c1,c2);
    }*/

    // After Repository and DAO merge :


}
