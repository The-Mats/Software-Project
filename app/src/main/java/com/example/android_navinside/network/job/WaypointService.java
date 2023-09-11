package com.example.android_navinside.network.job;


import com.example.android_navinside.ui.login.data.model.LoggedInUser;

import retrofit2.Call;
import retrofit2.http.DELETE;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface WaypointService {

    //TODOs Update müssen die änderbaren Variablen von Waypoint angegeben werden.
    @POST("/api/waypoint")
    Call<Waypoint> createWaypoint(Waypoint waypoint);

    @PUT("/api/waypoint/{id}")
    Call<Waypoint>  updateWaypoint(@Path("id") long id, @Query("image") byte[] image);

    @DELETE("/api/waypoint/{id}")
    Call<Waypoint> deleteWaypoint(@Path("id") long id);

}
