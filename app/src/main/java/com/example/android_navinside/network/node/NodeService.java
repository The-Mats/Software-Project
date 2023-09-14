package com.example.android_navinside.network.node;


import com.example.android_navinside.model.Node;

import java.util.Date;

import retrofit2.Call;
import retrofit2.http.DELETE;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface NodeService {

    //TODOs Update müssen die änderbaren Variablen von Waypoint angegeben werden.
    @POST("/api/waypoint")
    Call<Node> createWaypoint(Node node);

    @PUT("/api/waypoint/{id}")
    Call<Node>  updateWaypoint(@Path("id") long id, @Query("image") byte[] image, @Query("name") String name);

    @DELETE("/api/waypoint/{id}")
    Call<Node> deleteWaypoint(@Path("id") long id);

    //TODOs MaintenanceObject
    @POST("/api/maintenance-object")
    Call<Node> createMaintenanceObject(Node node);

    @PUT("/api/maintenance-object/{id}")
    Call<Node>  updateMaintenanceObject(@Path("id") long id, @Query("image") byte[] image, @Query("name") String name, @Query("lastComplete") Date lastComplete);

    @DELETE("/api/maintenance-object/{id}")
    Call<Node> deleteMaintenanceObject(@Path("id") long id);

}
