package de.navinside.restController.web;

import de.navinside.model.Node;
import de.navinside.repository.LocationRepository;
import de.navinside.repository.NodeRepository;
import de.navinside.repository.TaskRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/webapi/maintenance-objects")
public class NodeWebRestController {


    @Autowired
    NodeRepository nodeRepository;

    @Autowired
    TaskRepository taskRepository;

    @Autowired
    LocationRepository locationRepository;

    Logger logger = LoggerFactory.getLogger(NodeWebRestController.class);

    private Map<String, Object> response(int status, String message) {
        return Map.of("status", status, "message", message);
    }
    @GetMapping("/by-location-id/{id}/grouped")
    public Map<String, List<Node>> getMaintenceObjectsByLocationIdGrouped(@PathVariable long id) {
        logger.info("Maintenance Objects from Location (" + id + ") requested.");
        List<Node> maintenanceObjects = nodeRepository.findByLocationIdAndIsMaintenanceObjectTrue(id);
        Map<String, List<Node>> groupedMaintenanceObjects = new LinkedHashMap<>();
        for (Node maintenanceObject : maintenanceObjects) {
            String name = maintenanceObject.getName().split(" ")[0];
            if (!groupedMaintenanceObjects.containsKey(name)) {
                groupedMaintenanceObjects.put(name, new ArrayList<>());
            }
            groupedMaintenanceObjects.get(name).add(maintenanceObject);
        }
        return groupedMaintenanceObjects;
    }

    @Transactional
    @DeleteMapping("/delete/{id}")
    public Object deleteMaintenanceObjectById(@PathVariable long id) {
        Optional<Node> optionalNode = nodeRepository.findById(id);
        if (optionalNode.isEmpty()) {
            return response(404, "Node not found");
        }
        if (!optionalNode.get().isMaintenanceObject()) {
            return optionalNode.get();
            //return response(404, "Node is not a maintenance object");
        }
        Node maintenanceObject = optionalNode.get();
        if (!optionalNode.get().isEditable()) {
            return response(403, "Maintenance object is not editable");
        }
        nodeRepository.delete(maintenanceObject);
        return response(200, "Maintenance object deleted");
    }


}
