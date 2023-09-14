package de.navinside.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
public class Waypoint {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @NotNull
    private String name;

    private byte[] image;

    @ManyToMany(mappedBy = "waypoints")
    private List<Task> tasks;

    @OneToMany(mappedBy = "start", cascade = CascadeType.ALL)
    private List<Edge> startEdges;

    @OneToMany(mappedBy = "end", cascade = CascadeType.ALL)
    private List<Edge> endEdges;
    private boolean isMaintenanceObject;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "location_id")
    private Location location;

    // Next attributes are only for Maintenance Objects, these are null for Waypoints
    private Date lastComplete;

    private String qrURL;

    @OneToMany(mappedBy = "maintenanceObject", cascade = CascadeType.ALL)
    private List<JobLog> jobLogs;

    protected Waypoint() {}

    public Waypoint(String name, Location location, boolean isMaintenanceObject) {
        this.isMaintenanceObject = isMaintenanceObject;
        this.name = name;
        this.tasks = new ArrayList<>();
        this.location = location;
    }


}
