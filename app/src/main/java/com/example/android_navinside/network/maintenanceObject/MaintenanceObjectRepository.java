package com.example.android_navinside.network.maintenanceObject;

import com.example.android_navinside.model.Node;

import java.util.Date;

import javax.inject.Inject;

import retrofit2.Call;

public class MaintenanceObjectRepository {
    private final MaintenanceObjectService maintenanceObjectService;


    @Inject
    public MaintenanceObjectRepository(MaintenanceObjectService maintenanceObjectService) {
        this.maintenanceObjectService = maintenanceObjectService;

    }
    //network
    Call<Node> createMaintenanceObject(Node node) {
        return maintenanceObjectService.createMaintenanceObject(node);
    }
    Call<Node> updateMaintenanceObject(long id, byte[] image, String name, Date lastComplete) {
        return maintenanceObjectService.updateMaintenanceObject(id, image, name, lastComplete);
    }
    Call<Node> deleteMaintenanceObject(long id) {
        return maintenanceObjectService.deleteMaintenanceObject(id);
    }
}
