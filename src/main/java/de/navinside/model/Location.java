package de.navinside.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import javax.persistence.*;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Location {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @NotNull
    private String address;

    @NotNull
    private String name;

    @OneToMany(mappedBy = "location", cascade = CascadeType.ALL, fetch = FetchType.EAGER) // fetch = FetchType.LAZY
    //@JsonIgnoreProperties("location")
    @JsonIgnore
    private List<MaintenanceObject> maintenanceObjects;

    @OneToMany(mappedBy = "location", cascade = CascadeType.ALL)
    //@JsonIgnoreProperties("location")
    @JsonIgnore
    private List<Task> tasks;
    protected Location() {}

    public Location(String name, String address) {
        this.name = name;
        this.address = address;
        this.maintenanceObjects = new ArrayList<>();
    }
}
