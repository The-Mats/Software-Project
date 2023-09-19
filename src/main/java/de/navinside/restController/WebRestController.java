package de.navinside.restController;


import de.navinside.controller.TaskController;
import de.navinside.model.Node;
import de.navinside.model.Task;
import de.navinside.repository.NodeRepository;
import de.navinside.repository.TaskRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/webapi")
public class WebRestController {

    @Autowired
    NodeRepository nodeRepository;

    @Autowired
    TaskRepository taskRepository;

    Logger logger = LoggerFactory.getLogger(WebRestController.class);

    @GetMapping("/maintenance-objects/by-location-id/{id}/grouped")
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

    @DeleteMapping("/tasks/delete/{id}")
    public Map<Object, Object> deleteTaskById(@PathVariable long id) {
        Map<Object, Object> response = new HashMap<>();

        Optional<Task> optionalTask = taskRepository.findById(id);
        if (optionalTask.isEmpty()) {
            response.put("message", "Task not found");
            response.put("status", 404);
            return response;
        }
        if (!optionalTask.get().isEditable()) {
            response.put("message", "Task not deletable");
            response.put("status", 403);
            return response;
        }
        response.put("message", "Task deleted");
        response.put("status", 200);
        taskRepository.deleteById(id);
        return response;
    }

}
