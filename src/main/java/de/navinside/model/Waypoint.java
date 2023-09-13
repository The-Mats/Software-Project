package de.navinside.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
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

    protected Waypoint() {}

    public Waypoint(String name) {
        this.name = name;
        this.tasks = new ArrayList<>();
    }


}
