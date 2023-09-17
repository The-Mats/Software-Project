package de.navinside.restController;


import de.navinside.model.Node;
import de.navinside.repository.NodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/webapi")
public class WebRestController {

    @Autowired
    NodeRepository nodeRepository;

    @GetMapping("/maintenance-objects/by-location-id/{id}/grouped")
    public Map<String, List<Node>> getMaintenceObjectsByLocationIdGrouped(@PathVariable long id) {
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

    @GetMapping("/maintenanceObjects/byId/{id}")
    public Node getMaintenceObjectsByNodeId(@PathVariable long id) {
        return nodeRepository.findById(id).orElse(null);
    }

}
