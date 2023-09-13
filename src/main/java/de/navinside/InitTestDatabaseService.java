package de.navinside;

import de.navinside.model.*;
import de.navinside.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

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
    WaypointRepository waypointRepository;

    String[] maintenanceObjectNames = {"Seifenspender", "Feuerlöscher", "Fenster", "Waschbecken", "Toilette"};

    String[] edgeDescriptions = {"Geradeaus.", "Links.", "Rechts.", "Hoch.", "Runter."};

    String[] taskNames = {"Reinigen", "Putzen", "Warten"};

    String[] waypointNames = {"Treppe", "Flur", "Kreuzung", "Tür"};

    @Autowired
    PasswordEncoder passwordEncoder;

    @Bean
    protected static PasswordEncoder getPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

    private List<MaintenanceObject> genObjects(Location loc1, Location loc2, int amount) {
        List<MaintenanceObject> objects = new ArrayList<>();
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
            name = maintenanceObjectNames[rand.nextInt(maintenanceObjectNames.length)];

            objects.add(new MaintenanceObject(name, location));

        }

        return objects;
    }

    private Task genTask(Location loc, List<MaintenanceObject> objects) {
        Random rand = new Random();
        List<MaintenanceObject> taskObjects = new ArrayList<>();
        for (MaintenanceObject object : objects) {
            if (loc.equals(object.getLocation())) {
                taskObjects.add(object);
            }
        }
        return new Task(loc.getName() + " " + taskNames[rand.nextInt(taskNames.length)], loc, taskObjects);
    }

    private List<Waypoint> genWaypoints(int amount) {
        List<Waypoint> waypoints = new ArrayList<>();
        Random rand = new Random();

        for (int i = 0; i < amount; i++) {
            waypoints.add(new Waypoint(waypointNames[rand.nextInt(waypointNames.length)] + " " + i));
        }

        return waypoints;
    }

    private List<Edge> genEdges(Task task, List<Waypoint> waypoints, int amount) {
        List<Edge> edges = new ArrayList<>();
        Random rand = new Random();

        List<Waypoint> allWaypoints = new ArrayList<>(waypoints);

        allWaypoints.addAll(task.getMaintenanceObjects());

        for (int i = 0; i < amount; i++) {
            edges.add(new Edge(allWaypoints.get(rand.nextInt(allWaypoints.size())), allWaypoints.get(rand.nextInt(allWaypoints.size())), edgeDescriptions[rand.nextInt(edgeDescriptions.length)]));
        }

        return edges;
    }

    public void init() {

        // Dont insert Testdata, if Database is already filled.
        if (!(accountRepository.count() == 0 && edgeRepository.count() == 0 && jobRepository.count() == 0 && locationRepository.count() == 0 && taskRepository.count() == 0 && waypointRepository.count() == 0)) {
            return;
        }

        Account account = new Account("Majolie", "test", passwordEncoder.encode("123"));
        Manager manager = new Manager("admin", "admin", passwordEncoder.encode("password"));

        Location loc1 = new Location("LMS8", "Ludewig-Meyn-Str. 8, 24118 Kiel");
        Location loc2 = new Location("CAP4", "Christian-Albrechts-Platz 4, 24118 Kiel");
        Location loc3 = new Location("Mats WG", "Ludewig-Meyn-Str. 15, 24118 Kiel");

        List<MaintenanceObject> maintenanceObjects = genObjects(loc1, loc2, 50);

        Task task1 = genTask(loc1, maintenanceObjects);
        Task task2 = genTask(loc2, maintenanceObjects);

        task1.setLastComplete(Date.from(Instant.now()));

        List<Waypoint> waypoints1 = genWaypoints(20);
        List<Waypoint> waypoints2 = genWaypoints(10);

        List<Edge> edges1 = genEdges(task1, waypoints1, 30);
        List<Edge> edges2 = genEdges(task2, waypoints2, 50);

        List<MaintenanceObject> maintenanceObjects2 = genObjects(loc1, loc2, 25);

        locationRepository.save(loc1);
        locationRepository.save(loc2);
        locationRepository.save(loc3);

        waypointRepository.saveAll(maintenanceObjects);
        waypointRepository.saveAll(maintenanceObjects2);

        waypointRepository.saveAll(waypoints1);
        waypointRepository.saveAll(waypoints2);

        taskRepository.save(task1);
        taskRepository.save(task2);

        edgeRepository.saveAll(edges1);
        edgeRepository.saveAll(edges2);

        accountRepository.save(account);
        accountRepository.save(manager);
    }

}

