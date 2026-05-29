package de.navinside.repository;


import de.navinside.model.Node;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface NodeRepository extends JpaRepository<Node, Long> {
    List<Node> findByLocationIdAndIsMaintenanceObjectTrue(long id);
    List<Node> findByIsMaintenanceObjectTrue();
    List<Node> findByIsMaintenanceObjectFalse();


}
