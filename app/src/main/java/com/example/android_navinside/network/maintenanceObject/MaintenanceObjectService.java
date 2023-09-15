package com.example.android_navinside.network.maintenanceObject;

import com.example.android_navinside.model.MaintenanceObject;

import java.util.Date;

import retrofit2.Call;
import retrofit2.http.DELETE;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface MaintenanceObjectService {
    @POST("/api/maintenance-object")
    Call<MaintenanceObject> createMaintenanceObject(MaintenanceObject waypoint);

    @PUT("/api/maintenance-object/{id}")
    Call<MaintenanceObject>  updateMaintenanceObject(@Path("id") long id, @Query("image") byte[] image, @Query("name") String name, @Query("lastComplete") Date lastComplete);

    @DELETE("/api/maintenance-object/{id}")
    Call<MaintenanceObject> deleteMaintenanceObject(@Path("id") long id);
}
