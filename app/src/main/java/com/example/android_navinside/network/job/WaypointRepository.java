package com.example.android_navinside.network.job;

import com.example.android_navinside.network.auth.AuthService;
import com.example.android_navinside.ui.login.data.model.LoggedInUser;

import javax.inject.Inject;

import retrofit2.Call;
import retrofit2.http.Path;
import retrofit2.http.Query;

public class WaypointRepository {
    private final WaypointService waypointService;


    @Inject
    public WaypointRepository(WaypointService waypointService) {
        this.waypointService = waypointService;

    }

    Call<Waypoint> createWaypoint(Waypoint waypoint) { return waypointService.createWaypoint(waypoint); }
    Call<Waypoint> updateWaypoint(long id, byte[] image) { return waypointService.updateWaypoint(id, image); }

    Call<Waypoint> deleteWaypoint(long id) { return waypointService.deleteWaypoint(id); }
}
