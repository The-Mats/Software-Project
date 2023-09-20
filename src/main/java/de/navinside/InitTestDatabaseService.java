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
    }
}

