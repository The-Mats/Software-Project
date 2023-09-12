package de.navinside.model;

import javax.persistence.*;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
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
    @JsonIgnore // Andere Tasks interessieren uns nicht
    private List<Task> tasks;

    @OneToMany(mappedBy = "start", cascade = CascadeType.ALL)
    //@JsonIgnoreProperties("start")
    @JsonIgnore
    private List<Edge> startEdges;

    @OneToMany(mappedBy = "end", cascade = CascadeType.ALL)
    //@JsonIgnoreProperties("end")
    @JsonIgnore
    private List<Edge> endEdges;

    protected Waypoint() {}

    public Waypoint(String name) {
        this.name = name;
        this.tasks = new ArrayList<>();
    }


}
