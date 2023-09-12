package de.navinside.model;

import javax.persistence.*;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.Entity;
import java.util.List;

@Entity
@Getter
@Setter
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @NotNull
    private String username;

    @NotNull
    private String password;

    private String name;

    // Please don't edit this
    @OneToMany(mappedBy = "assigned", cascade = CascadeType.ALL)
    private List<Job> jobs;

    protected Account() {}

    public Account(String username, String password) {
        this.username = username;
        this.password = password;
    }
}
