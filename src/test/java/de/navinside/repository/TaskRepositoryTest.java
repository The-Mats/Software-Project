package de.navinside.repository;


import de.navinside.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;


import java.util.ArrayList;


@Transactional
@SpringBootTest
@ActiveProfiles({"test","default"})
public class TaskRepositoryTest {

    @Autowired
    TaskRepository taskRepository;

    @Autowired
    NodeRepository nodeRepository;

    @Autowired
    LocationRepository locationRepository;

    @Autowired
    AccountRepository accountRepository;

    @Autowired
    JobRepository jobRepository;

    @Autowired
    JobLogRepository jobLogRepository;

    @Autowired
    EdgeRepository edgeRepository;

    private Location location;
    private Account account;


    // This is a big Test, but we need to see if Cascading works correctly
    @BeforeEach
    public void addTaskAndLocationAndNodes() {
        location = new Location("CAU", "Olshausenstraße");

        Task task = new Task("OHP reinigen", location, new ArrayList<>());
        location.getTasks().add(task);


        Node maintenanceObject = Node.createMaintenanceObject("Toilette OG", location);
        location.getMaintenanceObjects().add(maintenanceObject); // Add MaintenanceO to Location

        Node maintenanceObject2 = Node.createMaintenanceObject("Tür", location);
        location.getMaintenanceObjects().add(maintenanceObject2);

        task.addNode(maintenanceObject2);
        task.setStart(maintenanceObject2);

        Node waypoint = Node.createWaypoint("Treppe A", task);
        task.getNodes().add(waypoint); // Add Waypoint to Task


        // Account hast to be saved on its own
        account = new Account("Mats", "Mats", "12345678", "manager");

        Job job = new Job(task, account);
        job.setTask(task);
        task.getJobs().add(job); // Need to add so that it can be persisted with it

        // Adding to task not necessary

        // JobLogs are created automatically

        Edge edge = new Edge(task, maintenanceObject2, waypoint, "Go up the stairs");
        task.getEdges().add(edge);

        accountRepository.save(account);
        account.getJobs().add(job);
        locationRepository.save(location);

    }

    @Test
    public void testPersistence() throws Exception {
        assertTrue(locationRepository.existsById(location.getId()), "Location was persisted"); // Check if location was persisted
        Task task = location.getTasks().get(0); // Check if task was persisted
        assertTrue(taskRepository.existsById(task.getId()), "Task was persisted");
        for (Node node : task.getNodes()) { // Check if all nodes were persisted
            System.out.println(node.getName());
            assertTrue(nodeRepository.existsById(node.getId()), "Node"+node.getId()+" was persisted");
        }
        for (Node node : location.getMaintenanceObjects()) {    // Check if all maintenance objects were persisted (Might not be in a task)
            assertTrue(nodeRepository.existsById(node.getId()), "Maintenance Object"+node.getId()+" was persisted");
        }
        assertTrue(accountRepository.existsById(account.getId()), "Account was persisted"); // Check if account was persisted
        Job job = account.getJobs().get(0); // Check if Job was persisted
        assertTrue(jobRepository.existsById(job.getId()), "Job was persisted"); // Check if Job Logs were persisted
        for (JobLog jobLog : job.getJobLogs()) {
            assertTrue(jobLogRepository.existsById(jobLog.getId()), "Job Log"+jobLog.getId()+" was persisted");
        }
        for (Edge edge : task.getEdges()) {
            assertTrue(edgeRepository.existsById(edge.getId()), "Edge"+edge.getId()+" was persisted");
        }
    }

    @Test
    public void testDelete() throws Exception {
        nodeRepository.deleteById(location.getTasks().get(0).getWaypoints().get(0).getId()); // Waypoints have to be deleted beforehand due to ManyToMany
        locationRepository.deleteById(location.getId());
        accountRepository.deleteById(account.getId()); // Account has to also be deleted on its own

        assertFalse(locationRepository.existsById(location.getId()), "Location was deleted"); // Check if location was deleted
        Task task = location.getTasks().get(0); // Check if task was deleted
        assertFalse(taskRepository.existsById(task.getId()), "Task was deleted");
        for (Node node : task.getNodes()) { // Check if all nodes were deleted
            System.out.println(node.getName());
            assertFalse(nodeRepository.existsById(node.getId()), "Node"+node.getId()+" was deleted");
        }
        for (Node node : location.getMaintenanceObjects()) {    // Check if all maintenance objects were deleted (Might not be in a task)
            assertFalse(nodeRepository.existsById(node.getId()), "Maintenance Object"+node.getId()+" was deleted");
        }
        assertFalse(accountRepository.existsById(account.getId()), "Account was deleted"); // Check if account was deleted
        Job job = account.getJobs().get(0); // Check if Job was deleted
        assertFalse(jobRepository.existsById(job.getId()), "Job was deleted"); // Check if Job Logs were deleted
        for (JobLog jobLog : job.getJobLogs()) {
            assertFalse(jobLogRepository.existsById(jobLog.getId()), "Job Log"+jobLog.getId()+" was deleted");
        }
        for (Edge edge : task.getEdges()) {
            assertFalse(edgeRepository.existsById(edge.getId()), "Edge"+edge.getId()+" was deleted");
        }
    }







}
