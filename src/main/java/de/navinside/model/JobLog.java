package de.navinside.model;

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIdentityReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Getter
@Setter
public class JobLog {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private Date completed;


    @ManyToOne @JoinColumn(name = "job_id")
    @JsonIdentityReference(alwaysAsId = true)
    @JsonProperty(value = "jobId")
    private Job job;

    @ManyToOne @JoinColumn(name = "maintenanceObject_id")
    @JsonIdentityReference(alwaysAsId = true)
    @JsonProperty(value = "maintenanceObjectId")
    private Node maintenanceObject;

    protected JobLog(Job job, Node maintenanceObject) throws IllegalArgumentException {
        if (maintenanceObject.isMaintenanceObject()) {
            this.job = job;
            this.maintenanceObject = maintenanceObject;
        } else throw new IllegalArgumentException("Node must be a MaintenanceObject");
    }

    protected JobLog() {};



}
