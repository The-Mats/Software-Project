package de.navinside.restController.util;

import de.navinside.model.Node;
import de.navinside.repository.NodeRepository;
import de.navinside.restController.web.NodeWebRestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class NodeHelper {

    @Autowired
    NodeRepository nodeRepository;

    Logger logger = LoggerFactory.getLogger(NodeHelper.class);
    public Map<String, List<Node>> getMaintenceObjectsByLocationIdGroupedLocal(long id) {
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

}
