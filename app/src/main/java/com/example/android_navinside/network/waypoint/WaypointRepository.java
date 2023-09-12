package com.example.android_navinside.network.waypoint;

import com.example.android_navinside.model.Waypoint;

import javax.inject.Inject;

import retrofit2.Call;

public class WaypointRepository {
    private final WaypointService waypointService;


    @Inject
    public WaypointRepository(WaypointService waypointService) {
        this.waypointService = waypointService;

    }
    //network
    Call<Waypoint> createWaypoint(Waypoint waypoint) { return waypointService.createWaypoint(waypoint); }
    Call<Waypoint> updateWaypoint(long id, byte[] image, String name) { return waypointService.updateWaypoint(id, image, name); }

    Call<Waypoint> deleteWaypoint(long id) { return waypointService.deleteWaypoint(id); }
}
