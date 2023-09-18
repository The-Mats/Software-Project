package com.example.android_navinside.network.node;

import com.example.android_navinside.model.Node;
import com.example.android_navinside.model.TaskNodeCrossRef;
import com.example.android_navinside.persistence.MobileDatabase;

import java.util.Date;
import java.util.List;

import javax.inject.Inject;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Single;
import retrofit2.Call;

public class NodeRepository {
    private final NodeService nodeService;

    private final MobileDatabase mobileDatabase;

    @Inject
    public NodeRepository(NodeService nodeService, MobileDatabase mobileDatabase) {
        this.nodeService = nodeService;
        this.mobileDatabase = mobileDatabase;
    }
    //network
    Call<Node> createWaypoint(Node node) { return nodeService.createWaypoint(node); }
    Call<Node> updateWaypoint(long id, byte[] image, String name) { return nodeService.updateWaypoint(id, image, name); }
    Call<Node> deleteWaypoint(long id) { return nodeService.deleteWaypoint(id); }

    //network
    Call<Node> createMaintenanceObject(Node node) {
        return nodeService.createMaintenanceObject(node);
    }
    Call<Node> updateMaintenanceObject(long id, byte[] image, String name, Date lastComplete) {
        return nodeService.updateMaintenanceObject(id, image, name, lastComplete);
    }
    Call<Node> deleteMaintenanceObject(long id) {
        return nodeService.deleteMaintenanceObject(id);
    }

    //Database operations

    // Database operations for Nodes
    public Single<Node> findOneNodeByIdFromDatabase(Long id){
        return this.mobileDatabase.getNodeDao().findOneNodeById(id);
    }

    public Completable insertNodeIntoDatabase(Node node, Long taskId){
        Completable c1 = this.mobileDatabase.getJobDao().updateNeedsSyncUpdateByTaskId(taskId,true);
        Completable c2 = this.mobileDatabase.getNodeDao().insertNode(node);
        Completable c3 = this.mobileDatabase.getTaskNodeCrossRefDao().insertTaskNodeCrossRef(new TaskNodeCrossRef(taskId, node.getId()));
        return Completable.mergeArray(c1,c2,c3);
    }


    public Completable UpdateNodeInDatabase(Node node, Long id){
        // Hier müssen alle syncs für die Tasks gesetzt werden
        Completable c1 = this.mobileDatabase.getJobDao().updateNeedsSyncUpdateByTaskId(id,true);
        Completable c2 = this.mobileDatabase.getNodeDao().updateNode(node);
        return Completable.mergeArray(c1,c2);
    }

    // Database operations for Waypoints
    public Single<Node> findOneWaypointByIdFromDatabase(Long id){
        return this.mobileDatabase.getNodeDao().findOneWaypointById(id);
    }


    // Database operations for MaintenanceObjects

    public Single<Node> findOneMaintenanceObjectDatabase(Long id){
        return this.mobileDatabase.getNodeDao().findOneMaintenanceObjectById(id);
    }
    public boolean isNodeWaypointFromDatabase(Long value) {
        // TODO
        return true;
    }

    public long findToNodeIdFromEdgeByIdFromDatabase(long nextStep) {
        // TODO
        return 0;
    }

    public long findFromNodeIdFromEdgeByIdFromDatabase(long previousStep) {
        // TODO
        return 0;
    }

    public String findDescriptionFromNodeById(Long value) {
        //TODO
        return "";
    }

    public String findDescriptionFromEdgeById(Long value) {
        //TODO
        return "";
    }

    public byte[] findImageFromEdgeByIdFromDatabase(Long value) {
        //TODO
        return new byte[1];
    }

    public byte[] findImageFromNodeByIdFromDatabase(Long value) {
        //TODO
        return new byte[1];
    }

    public String findNameFromNodeById(Long value) {
        //TODO
        return "";
    }

    public Single<List<Node>> findAllWaypointsByTaskIdFromDatabase(Long taskId){
        return this.mobileDatabase.getTaskNodeCrossRefDao().findAllWaypointsByTaskId(taskId);
    }

    public Single<List<Node>> findAllMaintenanceObjectsByTaskIdFromDatabase(Long taskId){
        return this.mobileDatabase.getTaskNodeCrossRefDao().findAllMaintenanceObjectsByTaskId(taskId);
    }
    public Single<List<Node>> findAllNodesByTaskIdFromDatabase(Long taskId){
        return this.mobileDatabase.getTaskNodeCrossRefDao().fidnAllNodesByTaskId(taskId);
    }

}
