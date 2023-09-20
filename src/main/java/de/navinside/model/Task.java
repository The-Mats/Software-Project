package de.navinside.model;

import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private String description;

    private Date lastComplete;

    @NotEmpty(message="Der Name darf nicht leer sein")
    private String name;

    @NotNull(message = "Der Auftrag muss einen Standort haben")
    @JsonIdentityReference(alwaysAsId = true)
    @JsonProperty(value = "locationId")
    @ManyToOne @JoinColumn(name = "location_id")
    private Location location;

    
    @OneToMany(mappedBy = "task", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Edge> edges = new ArrayList<>();

    @OneToMany(mappedBy = "task", cascade = CascadeType.ALL)
    @JsonIgnore // Die anderen Jobs interessieren uns auch nicht
    private List<Job> jobs = new ArrayList<>();

    // Maintenance Objects und Wegpunkte sind relevant
    @JsonIgnore
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE}) @JoinTable(
            name = "node_task",
            joinColumns = @JoinColumn(name = "task_id"),
            inverseJoinColumns = @JoinColumn(name = "node_id")
    )
    private List<Node> nodes = new ArrayList<>();

    // This is the starting waypoint! The edges can then be user for further navigation
    // Realtion is UNI-Directional
    @OneToOne
    @JoinColumn(name = "start_id")
    @JsonIdentityReference(alwaysAsId = true)
    @JsonProperty(value = "firstNodeId")
    private Node start;

    protected Task() {}

    public Task(String name, Location location, List<Node> maintenanceObjects) {
        this.name = name;
        this.location = location;
        this.nodes = maintenanceObjects;
    }

    @JsonIgnore
    public void addNode(Node node) {
        nodes.add(node);
    }

    @JsonIgnore
    public List<Node> getMaintenanceObjects() {
        List<Node> maintenanceObjects = new ArrayList<>();
        for (Node node : nodes) {
            if (node.isMaintenanceObject()) {
                maintenanceObjects.add(node);
            }
        }
        return maintenanceObjects;
    }

    @JsonIgnore
    public List<Node> getWaypoints() {
        List<Node> maintenanceObjects = new ArrayList<>();
        for (Node node : nodes) {
            if (!node.isMaintenanceObject()) {
                maintenanceObjects.add(node);
            }
        }
        return maintenanceObjects;
    }

    @JsonIgnore
    public void setStart(Node node) {
        if (node.isMaintenanceObject() && nodes.contains(node)) {
            start = node;
        } else throw new IllegalArgumentException("This Node is not a Maintenance Object or not in the task.");
    }


    // checks if job is editable, to prevent erros with database synchronization between app and web
    @JsonIgnore
    public boolean isEditable() {
        return this.jobs.stream().noneMatch(job -> job.getCompleted() == null);
    }

    @JsonIgnore
    public void setMaintenanceObjects(List<Node> maintenanceObjects) {
        nodes.removeIf(Node::isMaintenanceObject);
        nodes.addAll(maintenanceObjects);
    }

}
