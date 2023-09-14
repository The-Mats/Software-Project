package de.navinside.controller;

import de.navinside.model.Location;
import de.navinside.model.Node;
import de.navinside.repository.LocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.*;

@Controller
@RequestMapping("/locations")
public class LocationController {

    @Autowired
    LocationRepository locationRepository;


    @GetMapping("")
    public String showLocationList(Model model) {
        List<Location> locationList = locationRepository.findAll();

        // Create LinkedHashMap, to keep the sequence and sort it by the Location Name
        Map<Location, Map<String, List<Node>>> groupedLocations = new LinkedHashMap<>();
        locationList.sort(Comparator.comparing(Location::getName));

        // Create the LinkedHashMap for each different MaintenanceObject of the Location and store them in one list
        for (Location loc : locationList) {
            Map<String, List<Node>> groupedObjects = new LinkedHashMap<>();
            for (Node object : loc.getMaintenanceObjects()) {
                if (!object.isMaintenanceObject()) {
                    continue;
                }
                if (!groupedObjects.containsKey(object.getName())) {
                    groupedObjects.put(object.getName(), new ArrayList<>());
                }
                groupedObjects.get(object.getName()).add(object);
            }
            groupedLocations.put(loc, groupedObjects);
        }



        model.addAttribute("groupedLocations", groupedLocations);

        return "location-list";
    }

    @GetMapping("/new")
    public String showNewLocation(Location location, Model model) {
        return "location-new";
    }

    @PostMapping("/new")
    public String saveLocation(Location location, BindingResult bindingResult, Model model) {
        List<Location> existingLocations = locationRepository.findByName(location.getName());
        for (Location existingLocation : existingLocations) {
            if (existingLocation.getAddress().equals(location.getAddress())) {
                model.addAttribute("location", location);
                model.addAttribute("location_exists", true);
                return "location-new";
            }
        }
        locationRepository.save(location);
        return "redirect:/locations";
    }

}
