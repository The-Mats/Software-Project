package de.navinside.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.sun.tools.javac.Main;
import javax.persistence.*;
import javax.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private Date lastComplete;

    @NotNull
    private String name;

    @NotNull
    @ManyToOne @JoinColumn(name = "location_id")
    private Location location;

    @OneToMany(mappedBy = "task", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Edge> edges;

    @NotNull
    @JsonIgnore
    @ManyToMany @JoinTable(
            name = "maintenance_task",
            joinColumns = @JoinColumn(name = "task_id"),
            inverseJoinColumns = @JoinColumn(name = "maintenance_id")
    )
    private List<MaintenanceObject> maintenanceObjects;


    @JsonIgnore
    @ManyToMany @JoinTable(
            name = "waypoint_task",
            joinColumns = @JoinColumn(name = "task_id"),
            inverseJoinColumns = @JoinColumn(name = "waypoint_id")
    )
    private List<Waypoint> waypoints;

    protected Task() {}

    public Task(String name, Location location, List<MaintenanceObject> maintenanceObjects) {
        this.name = name;
        this.location = location;
        this.maintenanceObjects = maintenanceObjects;
    }

}
