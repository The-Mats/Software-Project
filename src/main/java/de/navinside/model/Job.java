package de.navinside.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private Date completed;

    @NotNull
    @ManyToOne @JoinColumn(name = "task_id")
    private Task task;

    @ManyToOne @JoinColumn(name = "assigned_id")
    private Account assigned;

    @OneToMany(mappedBy = "job", cascade = CascadeType.ALL)
    private List<JobLog> jobLogs;


    // Default Constructor to create Empty Job.
    protected Job() {}

    /**
     * Konstruktor mit allen notwendigen Informationen
     * @param task Der Template Auftrag
     */
    public Job(Task task) {
        this.task = task;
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
