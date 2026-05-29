package de.navinside.model;

import com.fasterxml.jackson.annotation.*;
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
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class Node {
    //!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
    // Common attributes
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    @JsonProperty(value = "isMaintenanceObject")
    private boolean isMaintenanceObject;

    @NotNull
    private String name;

    private byte[] image;

    private String description;


    private boolean isNewNode;

    @OneToMany(mappedBy = "start", cascade = CascadeType.ALL)
    //@JsonIgnoreProperties("start")
    @JsonIgnore
    private List<Edge> startEdges = new ArrayList<>();

    @OneToMany(mappedBy = "end", cascade = CascadeType.ALL)
    //@JsonIgnoreProperties("end")
    @JsonIgnore
    private List<Edge> endEdges = new ArrayList<>();


    // MaintenanceObjects both can have multiple tasks (Waypoints not at this point)
    @JsonIgnore
    @ManyToMany(mappedBy = "nodes", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private List<Task> tasks = new ArrayList<>();


    //!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
    // Only MaintenanceObject attributes
    @ManyToOne(fetch = FetchType.LAZY) 
    @JoinColumn(name = "location_id")
    @JsonIdentityReference(alwaysAsId = true)
    @JsonProperty(value = "locationId")
    private Location location;

    private Date lastCompleted;

    private String qrURL;

    @OneToMany(mappedBy = "maintenanceObject", cascade = CascadeType.ALL)
    @JsonIgnore // Joblogs über Tasks erhalten
    private List<JobLog> jobLogs = new ArrayList<>();



    //!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
    // Constructor logic
    private Node(String name, Task task){
        this.name = name;
        this.isMaintenanceObject = false;
        tasks.add(task);
        task.getNodes().add(this);
    }

    private Node(String name, Location location){
        this.name = name;
        this.qrURL = qrURL;
        this.location = location;
        this.isMaintenanceObject = true;
    }

    protected Node() {}

    @JsonIgnore
    public static Node createWaypoint(String name, Task task){
        return new Node(name, task);
    }

    @JsonIgnore
    public static Node createMaintenanceObject(String name, Location location){
        return new Node(name,location);
    }

    @JsonIgnore
    public boolean isEditable() {
        return tasks.stream().allMatch(Task::isEditable);
    }

}
