package de.navinside.controller;

import de.navinside.model.Location;
import de.navinside.model.Node;
import de.navinside.repository.LocationRepository;
import de.navinside.repository.NodeRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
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

    @Autowired
    NodeRepository nodeRepository;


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
                String identifier = object.getName().split(" ")[0];
                if (!groupedObjects.containsKey(identifier)) {
                    groupedObjects.put(identifier, new ArrayList<>());
                }
                groupedObjects.get(identifier).add(object);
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

    @Transactional
    @PostMapping("/new")
    public String saveLocation(Location location, BindingResult bindingResult, Model model, HttpServletRequest request) {
        List<Location> existingLocations = locationRepository.findByName(location.getName());
        for (Location existingLocation : existingLocations) {
            if (existingLocation.getAddress().equals(location.getAddress())) {
                model.addAttribute("location", location);
                model.addAttribute("location_exists", true);
                return "location-new";
            }
        }

        Enumeration<String> parameterNames = request.getParameterNames();
        List<Node> maintenanceObjects = new ArrayList<>();

        while (parameterNames.hasMoreElements()) {
            String parameterName = parameterNames.nextElement();
            if (!parameterName.startsWith("object")) continue;
            maintenanceObjects.add(Node.createMaintenanceObject(request.getParameter(parameterName), location));
        }

        locationRepository.save(location);
        nodeRepository.saveAll(maintenanceObjects);
        return "redirect:/locations";
    }

}
