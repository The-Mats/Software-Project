package de.navinside.restController.web;

import de.navinside.model.Location;
import de.navinside.model.Node;
import de.navinside.model.Task;
import de.navinside.repository.LocationRepository;
import de.navinside.repository.NodeRepository;
import de.navinside.repository.TaskRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/webapi/locations")
public class LocationWebRestController {

    @Autowired
    NodeRepository nodeRepository;

    @Autowired
    TaskRepository taskRepository;

    @Autowired
    LocationRepository locationRepository;

    Logger logger = LoggerFactory.getLogger(LocationWebRestController.class);

    private Map<String, Object> response(int status, String message) {
        return Map.of("status", status, "message", message);
    }

    @Transactional
    @DeleteMapping("/delete/{id}")
    public Object deleteLocationById(@PathVariable long id) {
        Optional<Location> optionalLocation = locationRepository.findById(id);
        if (optionalLocation.isEmpty()) {
            return response(404, "Location not found");
        }
        Location location = optionalLocation.get();
        if (!location.isDeletable()) {
            return response(403, "Location not deletable");
        }
        for (Task task : location.getTasks()) {
            nodeRepository.deleteAll(task.getNodes());
        }
        locationRepository.delete(location);
        return response(200, "Location deleted");
    }

}
