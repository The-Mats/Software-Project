package de.navinside.repository;

import de.navinside.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByNameContains(String name);
    List<Task> findByLocationNameContains(String name);
    List<Task> findByNodesIsMaintenanceObjectTrueAndNodesNameContains(String name);

    Task findByNameIgnoreCase(String name);

}
