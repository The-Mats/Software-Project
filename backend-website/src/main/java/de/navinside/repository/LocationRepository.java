package de.navinside.repository;

import de.navinside.model.Location;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LocationRepository extends JpaRepository<Location, Long> {
    List<Location> findByNameContains(String name);

    Location findByNameIgnoreCase(String name);
}
