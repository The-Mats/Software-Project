package de.navinside.model;

import javax.persistence.*;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.Getter;
import lombok.Setter;


/**
 * Kanten, mit Wegbeschreibung, welche zwei Wegpunkte verbinden.
 */

@Entity
@Getter
@Setter
public class Edge {

    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private String description;

    private byte[] image;

    @NotNull
    @ManyToOne @JoinColumn(name = "start_id")
    private Waypoint start;

    @NotNull
    @ManyToOne @JoinColumn(name = "end_id")
    private Waypoint end;

    @ManyToOne @JoinColumn(name = "task_id")
    private Task task;

    // Default Constructor to create Empty Edge.
    protected Edge() {}

    /**
     * Konstruktor mit allen notwendigen Informationen
     * @param start Startknoten, von welchem die Kante ausgeht
     * @param end Endknote, auf welchem die Kante endet
     * @param description Wegbeschreibung für die Kante
     */
    public Edge(Waypoint start, Waypoint end, String description) {
        this.start = start;
        this.end = end;
        this.description = description;
    }

}
