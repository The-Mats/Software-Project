package de.navinside.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import jakarta.persistence.Entity;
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

    @NotNull
    private String name;

    @NotNull
    private String role;

    // Please don't edit this
    @OneToMany(mappedBy = "assigned", cascade = CascadeType.ALL)
    private List<Job> jobs;

    protected Account() {}

    public Account(String name, String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.name = name;
        this.role = role;
    }
}
