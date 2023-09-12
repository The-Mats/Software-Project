package de.navinside.model;

import javax.persistence.*;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
    private Job job;

    @ManyToOne @JoinColumn(name = "maintenanceObject_id")
    private MaintenanceObject maintenanceObject;
    //@ManyToOne
    //????
    //private Object object;



}
