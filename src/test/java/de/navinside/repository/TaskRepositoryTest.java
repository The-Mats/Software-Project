package de.navinside.repository;

import de.navinside.model.Location;
import de.navinside.model.Node;
import de.navinside.model.Task;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.ArrayList;

@SpringBootTest
@Transactional
public class TaskRepositoryTest {


    @Autowired
    TaskRepository taskRepository;

    @Autowired
    NodeRepository nodeRepository;

    @Autowired
    LocationRepository locationRepository;

    private Location location;

    @BeforeEach
    public void addTaskAndLocationAndNodes() {
        location = new Location("CAU", "Olshausenstraße");

        Task task = new Task("OHP reinigen", location, new ArrayList<>());
        location.getTasks().add(task);

        Node maintenanceObject = Node.createMaintenanceObject("Toilette OG", location);
        location.getMaintenanceObjects().add(maintenanceObject); // Add MaintenanceO to Location


        Node waypoint = Node.createWaypoint("Treppe A", task);
        task.getNodes().add(waypoint); // Add Waypoint to Task



        location = locationRepository.save(location);
    }

    @Test
    public void testPersistence() throws Exception {
        assertTrue(locationRepository.existsById(location.getId()));
        Task task = location.getTasks().get(0);
        assertTrue(taskRepository.existsById(task.getId()));
        for (Node node : task.getNodes()) {
            System.out.println(node.getName());
            assertTrue(nodeRepository.existsById(node.getId()));
        }
    }



}
