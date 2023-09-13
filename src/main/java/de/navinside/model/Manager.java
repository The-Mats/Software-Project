package de.navinside.model;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Manager extends Account {

    protected Manager() {}

    public Manager(String name, String username, String password) {
        super(name, username, password);
    }

}
