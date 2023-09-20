package de.navinside.controller;

import de.navinside.model.Location;
import de.navinside.model.Node;
import de.navinside.repository.LocationRepository;
import de.navinside.repository.NodeRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
@RequestMapping("/maintenance-objects")
public class MaintenanceObjectController {

    @Autowired
    NodeRepository nodeRepository;

    @Autowired
    LocationRepository locationRepository;

    @GetMapping("/{id}")
    public String showMaintenanceObject(Model model, @PathVariable Long id) {
        Optional<Node> maintenanceObject = nodeRepository.findById(id);
        if (maintenanceObject.isPresent() && maintenanceObject.get().isMaintenanceObject()) {
            model.addAttribute("object", maintenanceObject.get());
            return "maintenance-object";
        } else {
            return "redirect:/error?objectNotFound";
        }

    }

    @GetMapping("/new")
    public String showNewMaintenanceObjects(Model model, @RequestParam(required = false) Long locationId) {
        if (locationId != null) {
            Optional<Location> optionalLocation = locationRepository.findById(locationId);
            optionalLocation.ifPresent(location -> model.addAttribute("selected_location", location));
        }
        model.addAttribute("locations", locationRepository.findAll());
        return "maintenance-objects-new";
    }

    @PostMapping("/new")
    public String saveMaintenanceObjects(Model model, Location location, HttpServletRequest request) {
        Enumeration<String> parameterNames = request.getParameterNames();
        Set<String> errors = new HashSet<String>();

        // check if location is set
        if (location.getName() == null) {
            errors.add("Es muss ein Standort gewählt werden.");
        }

        List<Node> newMaintenanceObjects = new ArrayList<>();
        while (parameterNames.hasMoreElements()) {
            String parameterName = parameterNames.nextElement();
            if (!parameterName.startsWith("object")) {
                continue;
            }
            String objectName = request.getParameter(parameterName);
            if (objectName.isEmpty()) {
                errors.add("Mindestens ein Wartungsobjekt hatte eine leere Bezeichnung.");
            }
            newMaintenanceObjects.add(Node.createMaintenanceObject(objectName, location));
        }

        if (!errors.isEmpty()) {
            model.addAttribute("errors", errors);
            model.addAttribute("maintenanceObjects", newMaintenanceObjects);
            if (location.getName() != null)
                model.addAttribute("selected_location", location);
            model.addAttribute("locations", locationRepository.findAll());
            return "maintenance-objects-new";
        }

        nodeRepository.saveAll(newMaintenanceObjects);
        return "redirect:/locations";
    }

}
