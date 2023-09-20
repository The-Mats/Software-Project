package de.navinside.restController.web;

import de.navinside.model.Node;
import de.navinside.model.Task;
import de.navinside.repository.LocationRepository;
import de.navinside.repository.NodeRepository;
import de.navinside.repository.TaskRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/webapi/tasks")
public class TaskWebRestController {

    @Autowired
    NodeRepository nodeRepository;

    @Autowired
    TaskRepository taskRepository;

    @Autowired
    LocationRepository locationRepository;

    Logger logger = LoggerFactory.getLogger(TaskWebRestController.class);

    private Map<String, Object> response(int status, String message) {
        return Map.of("status", status, "message", message);
    }

    @Transactional
    @DeleteMapping("/{taskId}/remove-maintenance-object/{objectId}")
    public Object removeMaintenanceObjectFromTask(@PathVariable long taskId, @PathVariable long objectId) {
        logger.info("Trying to delete object (" + objectId + ") in task (" + taskId + ")");

        Optional<Task> optionalTask = taskRepository.findById(taskId);
        if (optionalTask.isEmpty()) {
            return response(404, "Task not found");
        }
        Task task = optionalTask.get();
        if (!task.isEditable()) {
            return response(403, "Object not removable from active task");
        }

        Optional<Node> optionalNode = nodeRepository.findById(objectId);
        if (optionalNode.isEmpty()) {
            return response(404, "Maintenance object not found");
        }

        Node maintenanceObject = optionalNode.get();

        if (!task.getMaintenanceObjects().contains(maintenanceObject)) {
            return response(403, "Maintenance object is not part of the task");
        }

        task.getNodes().remove(maintenanceObject);
        return response(200, "Object removed from task");
    }


    @Transactional
    @DeleteMapping("/delete/{id}")
    public Object deleteTaskById(@PathVariable long id) {
        logger.info("Trying to delete task (" + id + ")");

        Optional<Task> optionalTask = taskRepository.findById(id);
        if (optionalTask.isEmpty()) {
            return response(404, "Task not found");
        }
        Task task = optionalTask.get();
        if (!task.isEditable()) {
            return response(403, "Task not deletable");
        }

        task.getNodes().stream().filter(node -> !node.isMaintenanceObject()
        ).forEach(waypoint -> {
            nodeRepository.delete(waypoint);
        });

        nodeRepository.deleteAll(task.getNodes().stream().filter(node -> !node.isMaintenanceObject()).toList());

        taskRepository.delete(task);
        return response(200, "Task deleted");
    }

}
