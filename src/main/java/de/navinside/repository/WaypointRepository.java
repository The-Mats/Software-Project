package de.navinside.repository;

import de.navinside.model.MaintenanceObject;
import de.navinside.model.Waypoint;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WaypointRepository extends JpaRepository<Waypoint, Long> {
    List<MaintenanceObject> findByLocationName(String name);
}
