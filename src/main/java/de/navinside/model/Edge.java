package de.navinside.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIdentityReference;
import com.fasterxml.jackson.annotation.JsonProperty;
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
    @JsonIdentityReference(alwaysAsId = true)
    @JsonProperty(value = "fromNodeId")
    private Node start;

    @NotNull
    @ManyToOne @JoinColumn(name = "end_id")
    @JsonIdentityReference(alwaysAsId = true)
    @JsonProperty(value = "toNodeId")
    private Node end;

    @NotNull
    @ManyToOne @JoinColumn(name = "task_id")
    @JsonIdentityReference(alwaysAsId = true)
    @JsonProperty(value = "taskId")
    private Task task;

    // Default Constructor to create Empty Edge.
    protected Edge() {}

    /**
     * Konstruktor mit allen notwendigen Informationen
     * @param start Startknoten, von welchem die Kante ausgeht
     * @param end Endknote, auf welchem die Kante endet
     * @param description Wegbeschreibung für die Kante
     */
    public Edge(Task task, Node start, Node end, String description) {
        if (task.getNodes().contains(start) && task.getNodes().contains(end)) {
            this.task = task;
            this.start = start;
            this.end = end;
            this.description = description;
        } else throw new IllegalArgumentException("Start or End are not in the given Task.");
    }

}
