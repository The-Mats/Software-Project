package de.navinside.repository;


import de.navinside.model.Node;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NodeRepository extends JpaRepository<Node, Long> {
    List<Node> findByLocationIdAndIsMaintenanceObjectTrue(long id);
    List<Node> findByIsMaintenanceObjectTrue();
    List<Node> findByIsMaintenanceObjectFalse();


}
