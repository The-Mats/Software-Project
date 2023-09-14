package de.navinside.model;

import javax.persistence.*;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private Date completed;

    @NotNull
    @ManyToOne @JoinColumn(name = "task_id")
    @JsonIdentityReference(alwaysAsId = true)
    @JsonProperty(value = "taskId")
    private Task task;


    @ManyToOne @JoinColumn(name = "assigned_id")
    @JsonIgnore // Account is not needed in Android-Model
    private Account assigned;


    @OneToMany(mappedBy = "job", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<JobLog> jobLogs;

    // Default Constructor to create Empty Job.
    protected Job() {}

    /**
     * Konstruktor mit allen notwendigen Informationen
     * @param task Der Template Auftrag
     */
    public Job(Task task, Account assigned) {
        this.task = task;
        this.assigned = assigned;
    }

    /**
     * Konstruktor mit allen notwendigen Informationen
     * @param task Der Template Auftrag
     * @param assigned Der zugewiesene Account
     */
    public Job(Task task, Account assigned) {
        this.task = task;
        this.assigned = assigned;
    }

}
