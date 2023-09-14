package com.example.android_navinside.network.waypoint;

import com.example.android_navinside.model.Node;

import javax.inject.Inject;

import retrofit2.Call;

public class WaypointRepository {
    private final WaypointService waypointService;


    @Inject
    public WaypointRepository(WaypointService waypointService) {
        this.waypointService = waypointService;

    }
    //network
    Call<Node> createWaypoint(Node node) { return waypointService.createWaypoint(node); }
    Call<Node> updateWaypoint(long id, byte[] image, String name) { return waypointService.updateWaypoint(id, image, name); }
    Call<Node> deleteWaypoint(long id) { return waypointService.deleteWaypoint(id); }

}
