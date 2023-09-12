package de.navinside.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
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
    @JsonIgnoreProperties("task")
    private List<Edge> edges;

    @OneToMany(mappedBy = "task", cascade = CascadeType.ALL)
    @JsonIgnore // Die anderen Jobs interessieren uns auch nicht
    private List<Job> jobs;

    // Maintenance Objects und Wegpunkte sind relevant
    @NotNull
    @ManyToMany @JoinTable(
            name = "maintenance_task",
            joinColumns = @JoinColumn(name = "task_id"),
            inverseJoinColumns = @JoinColumn(name = "maintenance_id")
    )
    private List<MaintenanceObject> maintenanceObjects;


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
