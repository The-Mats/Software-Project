package de.navinside.controller;

import de.navinside.model.Location;
import de.navinside.model.MaintenanceObject;
import de.navinside.repository.LocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.*;

@Controller
public class LocationController {

    @Autowired
    LocationRepository locationRepository;


    @GetMapping("/locations")
    public String showLocationList(Model model) {
        List<Location> locationList = locationRepository.findAll();

        // Create LinkedHashMap, to keep the sequence and sort it by the Location Name
        Map<Location, Map<String, List<MaintenanceObject>>> groupedLocations = new LinkedHashMap<>();
        locationList.sort(Comparator.comparing(Location::getName));

        // Create the LinkedHashMap for each different MaintenanceObject of the Location and store them in one list
        for (Location loc : locationList) {
            Map<String, List<MaintenanceObject>> groupedObjects = new LinkedHashMap<>();
            for (MaintenanceObject object : loc.getMaintenanceObjects()) {
                if (!groupedObjects.containsKey(object.getName())) {
                    groupedObjects.put(object.getName(), new ArrayList<>());
                }
                groupedObjects.get(object.getName()).add(object);
            }
            groupedLocations.put(loc, groupedObjects);
        }



        model.addAttribute("groupedLocations", groupedLocations);

        return "locations-list";
    }




}
