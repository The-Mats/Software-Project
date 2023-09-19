package de.navinside.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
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

    @NotNull(message = "Ein Auftrag muss gewählt werden")
    @ManyToOne @JoinColumn(name = "task_id")
    @JsonIdentityReference(alwaysAsId = true)
    @JsonProperty(value = "taskId")
    private Task task;

    @NotNull(message = "Ein Konto muss gewählt werden")
    @ManyToOne @JoinColumn(name = "assigned_id")
    @JsonIgnore // Account is not needed in Android-Model
    private Account assigned;


    @OneToMany(mappedBy = "job", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<JobLog> jobLogs = new ArrayList<>();

    // Default Constructor to create Empty Job.
    protected Job() {}

    /**
     * Konstruktor mit allen notwendigen Informationen
     * @param task Der Template Auftrag
     * @param assigned Der zugewiesene Account
     */
    public Job(Task task, Account assigned) {
        this.task = task;
        this.assigned = assigned;
    }

    public void setTask(Task task) {
        this.task = task;
        // Create Joblogs for each maintenance Object
        for (Node mainObj : task.getMaintenanceObjects()) {
            jobLogs.add(new JobLog(this, mainObj));
        }
    }

}
