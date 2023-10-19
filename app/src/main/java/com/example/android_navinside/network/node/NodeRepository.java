package com.example.android_navinside.network.node;

import android.util.Log;

import com.example.android_navinside.model.Image;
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

    public Completable UpdateNodeInDatabase(Node node, Long taskId){
        Completable c1 = this.mobileDatabase.getJobDao().updateNeedsSyncUpdateByTaskId(taskId,true);
        Completable c2 = this.mobileDatabase.getNodeDao().updateNode(node);
        return Completable.mergeArray(c1,c2);
    }

    // Database operations for Waypoints
    public Single<Node> findOneWaypointByIdFromDatabase(Long id){
        return this.mobileDatabase.getNodeDao().findOneWaypointById(id);
    }

    public Single<Node> findStartNodeByJobIdFromDatabase(Long id){
        return this.mobileDatabase.getNodeDao().findStartNodeByJobId(id);
    }


    // needSyncUpdate must be set manually
    public long insertNodeReturnLong(Node node){
        return this.mobileDatabase.getNodeDao().insertNodeReturnLong(node);
    }

    public Completable setNodeCrossref(Long taskId, Long nodeId) {
        return this.mobileDatabase.getTaskNodeCrossRefDao().insertTaskNodeCrossRef(new TaskNodeCrossRef(taskId, nodeId));
    }


    // Database operations for MaintenanceObjects

    public Single<Node> findOneMaintenanceObjectFromDatabase(Long id){
        return this.mobileDatabase.getNodeDao().findOneMaintenanceObjectById(id);
    }

    public Completable deleteNodeFromDatabase(Long taskId, Long nodeId){
        Completable c1 = this.mobileDatabase.getJobDao().updateNeedsSyncUpdateByTaskId(taskId,true);
        Completable c2 = this.mobileDatabase.getTaskNodeCrossRefDao().deleteNodeForTask(taskId,nodeId);
        return Completable.mergeArray(c1,c2);
    }

    public Single<List<Node>> findAllWaypointsByTaskIdFromDatabase(Long taskId){
        return this.mobileDatabase.getTaskNodeCrossRefDao().findAllWaypointsByTaskId(taskId);
    }

    public Single<List<Node>> findAllMaintenanceObjectsByTaskIdFromDatabase(Long taskId){
        return this.mobileDatabase.getTaskNodeCrossRefDao().findAllMaintenanceObjectsByTaskId(taskId);
    }
    public Single<List<Node>> findAllNodesByTaskIdFromDatabase(Long taskId){
        return this.mobileDatabase.getTaskNodeCrossRefDao().findAllNodesByTaskId(taskId);
    }

    //Database operations for Images

    public Single<Image> findOneImageByIdFromDatabase(Long imageId){
        return this.mobileDatabase.getImageDao().findOneImageById(imageId);
    }
    public Single<Long> insertImageInDatabase(Image image){
        return mobileDatabase.getImageDao().insertImage(image);
    }
}
