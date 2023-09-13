package de.navinside.model;


import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
public class MaintenanceObject extends Waypoint {

    private Date lastComplete;

    private String qrURL;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "location_id")
    private Location location;


    @OneToMany(mappedBy = "maintenanceObject", cascade = CascadeType.ALL)
    private List<JobLog> jobLogs;

    @ManyToMany(mappedBy = "maintenanceObjects")
    private List<Task> tasks;

    protected MaintenanceObject() {}

    public MaintenanceObject(String name, Location location) {
        super(name);
        this.location = location;
        //location.addMaintenanceObject(this);
    }
}
