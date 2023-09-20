package de.navinside.controller.popup;


import de.navinside.model.Node;
import de.navinside.model.Task;
import de.navinside.repository.NodeRepository;
import de.navinside.repository.TaskRepository;
import de.navinside.restController.util.NodeHelper;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
@RequestMapping("/popup/tasks")
public class TaskPopupController {

    @Autowired
    TaskRepository taskRepository;

    @Autowired
    NodeRepository nodeRepository;

    @Autowired
    NodeHelper nodeHelper;

    @GetMapping("/edit/{id}")
    public String showEditTaskPopup(@PathVariable long id, Model model, HttpServletResponse response) {
        Optional<Task> optionalTask = taskRepository.findById(id);

        if (optionalTask.isEmpty() ) {
            response.setStatus(404);
            return "empty";
        }

        if (!optionalTask.get().isEditable()) {
            response.setStatus(403);
            return "empty";
        }

        Task task = optionalTask.get();

        model.addAttribute("maintenanceObjects", nodeHelper.getMaintenceObjectsByLocationIdGroupedLocal(task.getLocation().getId()));
        model.addAttribute("task", task);

        return "popup-task-edit";
    }

    @Transactional
    @PutMapping("/edit/{id}")
    public String putEditTaskPopup(@PathVariable long id, Model model, HttpServletResponse response, @RequestBody Map<String, Object> body) {
        Optional<Task> optionalTask = taskRepository.findById(id);
        if (optionalTask.isEmpty()) {
            response.setStatus(404);
            return "empty";
        }
        Task task = optionalTask.get();

        Collection<String> errors = new HashSet<>();

        String name = body.get("name").toString();
        String description = body.get("description").toString();
        List<String> objects = (List<String>) body.get("objects");

        // check if name is empty
        if (name.isEmpty()) {
            errors.add("Der Name darf nicht leer sein");
        }

        Task existingTask = taskRepository.findByNameIgnoreCase(name);
        // check if name is taken
        if (existingTask != null && existingTask.getId() != task.getId()) {
            errors.add("Ein Auftrag mit diesem Namen existiert bereits.");
        }

        // check if objects are empty
        if (objects.isEmpty()) {
            errors.add("Es muss mindestens ein Wartungsobjekt ausgewählt sein.");
        }


        List<Node> maintenanceObjects = new ArrayList<>();
        // get the maintenance objects from database
        for (String idString : objects) {
            long objectId;
            try {
                objectId = Long.parseLong(idString);
            } catch (NumberFormatException e) {
                errors.add("Mindestens ein Wartungsobjekt wurde nicht gefunden");
                continue;
            }
            Optional<Node> optionalNode = nodeRepository.findById(objectId);
            if (optionalNode.isEmpty()) {
                errors.add("Mindestens ein Wartungsobjekt wurde nicht gefunden.");
                continue;
            }
            Node maintenanceObject = optionalNode.get();
            if (!maintenanceObject.isMaintenanceObject()) {
                errors.add("Mindestens ein Wartungsobjekt wurde nicht gefunden.");
                continue;
            }
            if (!maintenanceObject.getLocation().equals(task.getLocation())) {
                errors.add("Mindestens ein Wartungsobjekt war nicht am richtigen Standort.");
                continue;
            }
            maintenanceObjects.add(maintenanceObject);
        }

        if (!errors.isEmpty()) {
            model.addAttribute("errors", errors);
            model.addAttribute("task", task);
            model.addAttribute("maintenanceObjects", nodeHelper.getMaintenceObjectsByLocationIdGroupedLocal(task.getLocation().getId()));
            response.setStatus(206);
            return "popup-task-edit";
        }


        task.setName(name);
        task.setDescription(description);
        task.setMaintenanceObjects(maintenanceObjects);
        response.setStatus(202);
        taskRepository.save(task);
        return "empty";
    }

}
