package com.example.android_navinside.network.maintenanceObject;

import com.example.android_navinside.model.MaintenanceObject;
import com.example.android_navinside.network.waypoint.WaypointService;

import java.util.Date;

import javax.inject.Inject;

import retrofit2.Call;
import retrofit2.http.DELETE;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public class MaintenanceObjectRepository {
    private final MaintenanceObjectService maintenanceObjectService;


    @Inject
    public MaintenanceObjectRepository(MaintenanceObjectService maintenanceObjectService) {
        this.maintenanceObjectService = maintenanceObjectService;

    }
    //network
    Call<MaintenanceObject> createMaintenanceObject(MaintenanceObject maintenanceObject) {
        return maintenanceObjectService.createMaintenanceObject(maintenanceObject);
    }
    Call<MaintenanceObject> updateMaintenanceObject(long id, byte[] image, String name, Date lastComplete) {
        return maintenanceObjectService.updateMaintenanceObject(id, image, name, lastComplete);
    }
    Call<MaintenanceObject> deleteMaintenanceObject(long id) {
        return maintenanceObjectService.deleteMaintenanceObject(id);
    }
}
