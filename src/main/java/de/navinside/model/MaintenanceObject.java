package de.navinside.model;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.Getter;
import lombok.Setter;
import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
public class MaintenanceObject extends Waypoint {

    private Date lastComplete;

    private String qrURL;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "location_id")
    @JsonIgnore // Location über Tasks erhalten
    private Location location;

    @OneToMany(mappedBy = "maintenanceObject", cascade = CascadeType.ALL)
    @JsonIgnore // Joblogs über Tasks erhalten
    private List<JobLog> jobLogs;

    @ManyToMany(mappedBy = "maintenanceObjects")
    @JsonIgnore // Andere Aufträge interessieren uns nicht
    private List<Task> tasks;

    protected MaintenanceObject() {}

    public MaintenanceObject(String name, Location location) {
        super(name);
        this.location = location;
        //location.addMaintenanceObject(this);
    }
}
