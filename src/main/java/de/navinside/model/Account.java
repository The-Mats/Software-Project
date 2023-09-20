package de.navinside.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "global_sequence")
    private long id;

    @NotNull(message = "Benutzername kann nicht leer sein")
    @Size(min = 1, message = "Benutzername kann nicht leer sein")
    private String username;

    @NotNull(message = "Passwort kann nicht leer sein")
    @Size(min = 1, message = "Passwort kann nicht leer sein")
    private String password;

    @NotNull(message = "Name kann nicht leer sein")
    @Size(min = 1, message = "Name kann nicht leer sein")
    private String name;

    @NotNull(message = "Rolle kann nicht leer sein")
    @Size(min = 1, message = "Rolle kann nicht leer sein")
    private String role;


    // Please don't edit this
    @OneToMany(mappedBy = "assigned", cascade = CascadeType.ALL)
    private List<Job> jobs = new ArrayList<>();

    protected Account() {}

    public Account(String name, String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.name = name;
        this.role = role;
    }

    @JsonIgnore
    public boolean isEquals(Account account) {
        return this.username.equals(account.username) && this.password.equals(account.password) && this.name.equals(account.name) && this.role.equals(account.role) ;
    }
}
