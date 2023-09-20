package de.navinside;

import de.navinside.model.*;
import de.navinside.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.*;

@Service
public class InitTestDatabaseService {

    @Autowired
    AccountRepository accountRepository;

    @Autowired
    EdgeRepository edgeRepository;

    @Autowired
    JobRepository jobRepository;

    @Autowired
    LocationRepository locationRepository;

    @Autowired
    TaskRepository taskRepository;

    @Autowired
    NodeRepository nodeRepository;

    @Autowired
    JobLogRepository jobLogRepository;


    String[] maintenanceObjectNames = {"Seifenspender", "Feuerlöscher", "Fenster", "Waschbecken", "Toilette"};
    String[] maintenanceObjectAdditionals = {"1.OG", "2.OG", "EG", "Keller"};
    String[] edgeDescriptions = {"Geradeaus.", "Links.", "Rechts.", "Hoch.", "Runter."};
    String[] taskNames = {"Reinigen", "Putzen", "Warten"};
    String[] waypointNames = {"Treppe", "Flur", "Kreuzung", "Tür"};

    @Autowired
    private PasswordEncoder passwordEncoder;


    private List<Node> genObjects(Location loc1, Location loc2, int amount) {
        List<Node> objects = new ArrayList<>();
        Random rand = new Random();

        for (int i = 0; i < amount; i++) {
            int loc = rand.nextInt(2);
            Location location;
            if (loc < 1) {
                location = loc1;
            } else {
                location = loc2;
            }

            String name;
            name = maintenanceObjectNames[rand.nextInt(maintenanceObjectNames.length)] + " " + maintenanceObjectAdditionals[rand.nextInt(maintenanceObjectAdditionals.length)];

            objects.add(Node.createMaintenanceObject(name, location));

        }

        return objects;
    }

    private Task genTask(Location loc, List<Node> objects) {
        Random rand = new Random();
        List<Node> taskObjects = new ArrayList<>();
        for (Node object : objects) {
            if (loc.equals(object.getLocation())) {
                taskObjects.add(object);
            }
        }
        return new Task(loc.getName() + " " + taskNames[rand.nextInt(taskNames.length)], loc, taskObjects);
    }

    private List<Node> genWaypoints(Task task, int amount) {
        List<Node> nodes = new ArrayList<>();
        Random rand = new Random();

        for (int i = 0; i < amount; i++) {
            nodes.add(Node.createWaypoint(waypointNames[rand.nextInt(waypointNames.length)] + " " + i, task));
        }

        return nodes;
    }

    private List<Edge> genEdges(Task task, List<Node> nodes, int amount) {
        List<Edge> edges = new ArrayList<>();
        Random rand = new Random();

        List<Node> allNodes = new ArrayList<>(nodes);

        allNodes.addAll(task.getNodes());

        for (int i = 0; i < amount; i++) {
            edges.add(new Edge(task, allNodes.get(rand.nextInt(allNodes.size())), allNodes.get(rand.nextInt(allNodes.size())), edgeDescriptions[rand.nextInt(edgeDescriptions.length)]));
        }

        return edges;
    }

    private List<JobLog> genJobLogs(Job job) {
        List<JobLog> jobLogs = new ArrayList<>();
        for (Node maintenanceObject : job.getTask().getMaintenanceObjects()) {
            //jobLogs.add(new JobLog(job, maintenanceObject));
        }
        return jobLogs;
    }

    @Transactional
    public void init() {

        // Don't insert Testdata, if Database is already filled.
        if (!(accountRepository.count() == 0 && edgeRepository.count() == 0 && jobRepository.count() == 0 && locationRepository.count() == 0 && taskRepository.count() == 0 && nodeRepository.count() == 0)) {
            return;
        }

        Location location = new Location("CAP3", "Christian-Albrechts-Platz 3, 24118 Kiel");

        Task task = new Task("CAP3 Türen überprüfen", location, new ArrayList<>());
        location.getTasks().add(task);

        Node maintenanceObject = Node.createMaintenanceObject("Toilette OG", location);
        location.getMaintenanceObjects().add(maintenanceObject); // Add MaintenanceO to Location

        Node maintenanceObject2 = Node.createMaintenanceObject("Tür Raum 100", location);
        location.getMaintenanceObjects().add(maintenanceObject2);

        Node maintenanceObject3 = Node.createMaintenanceObject("Tür Raum 101", location);
        location.getMaintenanceObjects().add(maintenanceObject3);

        Node maintenanceObject4 = Node.createMaintenanceObject("Tür Raum 200", location);
        location.getMaintenanceObjects().add(maintenanceObject4);

        Node maintenanceObject5 = Node.createMaintenanceObject("Tür Raum 201", location);
        location.getMaintenanceObjects().add(maintenanceObject5);

        Node maintenanceObject6 = Node.createMaintenanceObject("Tür Raum 300", location);
        location.getMaintenanceObjects().add(maintenanceObject6);

        task.addNode(maintenanceObject2);
        task.addNode(maintenanceObject3);
        task.addNode(maintenanceObject4);
        task.addNode(maintenanceObject5);
        task.addNode(maintenanceObject6);

        task.setStart(maintenanceObject2);

        Node waypoint1 = Node.createWaypoint("Treppe A", task);
        Node waypoint2 = Node.createWaypoint("Treppe B", task);
        task.getNodes().add(waypoint1); // Add Waypoint to Task
        task.getNodes().add(waypoint2);

        task.setLastComplete(Date.from(Instant.now()));

        // Account hast to be saved on its own
        Account admin = new Account("admin", "admin", passwordEncoder.encode("password"), "manager");
        Account account1 = new Account("Mats", "Mats", passwordEncoder.encode("123"), "manager");
        Account account2 = new Account("Fynn", "fynn", passwordEncoder.encode("lol"), "manager");
        Account service = new Account("Service", "service", passwordEncoder.encode("123"), "service");

        Job job = new Job(task, account1);
        job.setTask(task);
        task.getJobs().add(job); // Need to add so that it can be persisted with it

        Task task2 = new Task("CAP3 Fenster Putzen", location, new ArrayList<>());
        location.getTasks().add(task2);

        Node maintenanceObject10 = Node.createMaintenanceObject("Fenster 1", location);
        location.getMaintenanceObjects().add(maintenanceObject10);
        Node maintenanceObject11 = Node.createMaintenanceObject("Fenster 2", location);
        location.getMaintenanceObjects().add(maintenanceObject11);
        Node maintenanceObject12 = Node.createMaintenanceObject("Fenster 3", location);
        location.getMaintenanceObjects().add(maintenanceObject12);
        Node maintenanceObject13 = Node.createMaintenanceObject("Fenster 4", location);
        location.getMaintenanceObjects().add(maintenanceObject13);
        Node maintenanceObject14 = Node.createMaintenanceObject("Fenster 5", location);
        location.getMaintenanceObjects().add(maintenanceObject14);
        Node maintenanceObject15 = Node.createMaintenanceObject("Fenster 6", location);
        location.getMaintenanceObjects().add(maintenanceObject15);
        Node maintenanceObject16 = Node.createMaintenanceObject("Fenster 7", location);
        location.getMaintenanceObjects().add(maintenanceObject16);
        Node maintenanceObject17 = Node.createMaintenanceObject("Fenster 8", location);
        location.getMaintenanceObjects().add(maintenanceObject17);

        task2.addNode(maintenanceObject10);
        task2.addNode(maintenanceObject11);
        task2.addNode(maintenanceObject12);
        task2.addNode(maintenanceObject13);
        task2.addNode(maintenanceObject14);
        task2.addNode(maintenanceObject15);
        task2.addNode(maintenanceObject16);
        task2.addNode(maintenanceObject17);

        Job job2 = new Job(task2, account1);
        job2.setTask(task2);
        task2.getJobs().add(job2);




        // Adding to task not necessary

        // JobLogs are created automatically

        Edge edge1 = new Edge(task, maintenanceObject2, maintenanceObject3, "Folgen Sie dem Flur zum nächsten Raum.");
        Edge edge2 = new Edge(task, maintenanceObject3, waypoint1, "Gehen Sie weiter den Flur entlang zur Treppe.");
        Edge edge3 = new Edge(task, waypoint1, maintenanceObject4, "Gehen Sie hoch in die nächste Etage, und rechts um die Ecke.");
        Edge edge4 = new Edge(task, maintenanceObject4, maintenanceObject5, "Folgen Sie dem Flur zum nächsten Raum.");
        Edge edge5 = new Edge(task, maintenanceObject5, waypoint2, "Gehen Sie weiter den Flur entlang zur Treppe.");
        Edge edge6 = new Edge(task, waypoint2, maintenanceObject6, "Gehen Sie hoch in die nächste Etage, und links um die Ecke.");
        task.getEdges().add(edge1);
        task.getEdges().add(edge2);
        task.getEdges().add(edge3);
        task.getEdges().add(edge4);
        task.getEdges().add(edge5);
        task.getEdges().add(edge6);

        accountRepository.save(account1);
        account1.getJobs().add(job);
        account1.getJobs().add(job2);
        accountRepository.save(account2);
        accountRepository.save(admin);
        accountRepository.save(service);
        locationRepository.save(location);

        /*
        Account account = new Account("Majolie", "test", passwordEncoder.encode("123"), "service");
        Account manager = new Account("admin", "admin", passwordEncoder.encode("password"), "manager");

        Location loc1 = new Location("LMS8", "Ludewig-Meyn-Str. 8, 24118 Kiel");
        Location loc2 = new Location("CAP4", "Christian-Albrechts-Platz 4, 24118 Kiel");
        Location loc3 = new Location("Mats WG", "Ludewig-Meyn-Str. 15, 24118 Kiel");

        List<Node> maintenanceObjects = genObjects(loc1, loc2, 50);

        Task task1 = genTask(loc1, maintenanceObjects);
        Task task2 = genTask(loc2, maintenanceObjects);
        Task task3 = genTask(loc1, maintenanceObjects);
        Task task4 = genTask(loc2, maintenanceObjects);
        Task task5 = genTask(loc1, maintenanceObjects);
        Task task6 = genTask(loc2, maintenanceObjects);
        Task task7 = genTask(loc1, maintenanceObjects);
        Task task8 = genTask(loc2, maintenanceObjects);


        task1.setLastComplete(Date.from(Instant.now()));

        List<Node> waypoints1 = genWaypoints(task1, 20);
        List<Node> waypoints2 = genWaypoints(task2, 10);

        //List<Edge> edges1 = genEdges(task1, waypoints1, 30);
        //List<Edge> edges2 = genEdges(task2, waypoints2, 50);

        List<Node> maintenanceObjects2 = genObjects(loc1, loc2, 25);

        Job job1 = new Job(task1, account);
        Job job2 = new Job(task2, account);
        Job job3 = new Job(task3, account);
        Job job4 = new Job(task4, account);
        Job job5 = new Job(task5, account);
        Job job6 = new Job(task6, account);
        Job job7 = new Job(task7, account);
        Job job8 = new Job(task8, account);

        //List<JobLog> jobLogs = genJobLogs(job1);

        locationRepository.save(loc1);
        locationRepository.save(loc2);
        locationRepository.save(loc3);

        nodeRepository.saveAll(maintenanceObjects);
        nodeRepository.saveAll(maintenanceObjects2);

        nodeRepository.saveAll(waypoints1);
        nodeRepository.saveAll(waypoints2);

        taskRepository.save(task1);
        taskRepository.save(task2);
        taskRepository.save(task3);
        taskRepository.save(task4);
        taskRepository.save(task5);
        taskRepository.save(task6);
        taskRepository.save(task7);
        taskRepository.save(task8);

        //edgeRepository.saveAll(edges1);
        //edgeRepository.saveAll(edges2);

        accountRepository.save(account);
        accountRepository.save(manager);

        jobRepository.save(job1);
        jobRepository.save(job2);
        jobRepository.save(job3);
        jobRepository.save(job4);
        jobRepository.save(job5);
        jobRepository.save(job6);
        jobRepository.save(job7);
        jobRepository.save(job8);

        //jobLogRepository.saveAll(jobLogs);
         */
    }
}

