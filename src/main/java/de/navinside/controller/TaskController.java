package de.navinside.controller;

import de.navinside.model.Node;
import de.navinside.model.Task;
import de.navinside.repository.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    TaskRepository taskRepository;

    @Autowired
    AccountRepository accountRepository;

    @Autowired
    JobRepository jobRepository;

    @Autowired
    LocationRepository locationRepository;

    @Autowired
    NodeRepository nodeRepository;

    Logger logger = LoggerFactory.getLogger(TaskController.class);

    @GetMapping("")
    public String showTasks(Model model) {
        List<Task> taskList = taskRepository.findAll();

        // Create LinkedHashMap, to keep the sequence and sort it by the Location Name
        Map<Task, Map<String, List<Node>>> groupedTasks = new LinkedHashMap<>();
        taskList.sort(Comparator.comparing(Task::getName));

        // Create the LinkedHashMap for each different MaintenanceObject of the Location and store them in one list
        for (Task task : taskList) {
            Map<String, List<Node>> groupedObjects = new LinkedHashMap<>();
            for (Node object : task.getMaintenanceObjects()) {
                if (!object.isMaintenanceObject()) {
                    continue;
                }
                String identifier = object.getName().split(" ")[0];
                if (!groupedObjects.containsKey(identifier)) {
                    groupedObjects.put(identifier, new ArrayList<>());
                }
                groupedObjects.get(identifier).add(object);
            }
            groupedTasks.put(task, groupedObjects);
        }
        model.addAttribute("groupedTasks", groupedTasks);
        return "task-list";
    }

    @GetMapping("/new")
    public String showNewTask(Model model) {
        model.addAttribute("task", new Task("",null, new ArrayList<>()));
        model.addAttribute("locations", locationRepository.findAll());
        return "task-new";
    }

    private List<Node> getMaintenanceObjectsFromRequest(HttpServletRequest request) throws NumberFormatException, NullPointerException {
        // Get all Parameternames, loop through them and identify the objects
        Enumeration<String> parameterNames = request.getParameterNames();
        List<Node> maintenanceObjects = new ArrayList<>();
        while (parameterNames.hasMoreElements()) {
            while (parameterNames.hasMoreElements()) {
                String parameterName = parameterNames.nextElement();
                if (!parameterName.startsWith("object")) {
                    continue;
                }

                // try to get the node from the repository
                long id = Long.parseLong(request.getParameter(parameterName));
                Optional<Node> optionalNode = nodeRepository.findById(id);

                // If Object wasn't found throw Exception
                if (optionalNode.isEmpty()) throw new NullPointerException("Ein Wartungsobjekt wurde nicht in der Datenbank gefunden.");

                maintenanceObjects.add(optionalNode.get());
            }
        }
        return maintenanceObjects;

    }

    @PostMapping("/new")
    public String saveTask(Task task, Model model, HttpServletRequest request) {
        Task existingTask = taskRepository.findByNameIgnoreCase(task.getName());
        List<String> errors = new ArrayList<>();


        // Check if name is taken
        if (existingTask != null) {
            errors.add("Ein Auftrag mit diesem Namen existiert bereits.");
        }

        // Check if name is empty
        if (task.getName().isEmpty()) {
            errors.add("Der Name darf nicht leer sein.");
        }

        // Check if Location is present
        if (task.getLocation() == null) {
            errors.add("Ein Auftrag muss einen Standort haben.");
        }

        // Read MaintenanceObjects and check if they're all valid and in
        // the correct location of the task
        List<Node> maintenanceObjects = new ArrayList<>();
        try {
            maintenanceObjects = getMaintenanceObjectsFromRequest(request);
            for (Node maintenanceObject : maintenanceObjects) {
                if (!maintenanceObject.getLocation().equals(task.getLocation())) {
                    throw new IllegalArgumentException("Ein Wartungsobjekt war nicht am richtigen Standort.");
                }
            }
        } catch (Exception e) {
            errors.add(e.getMessage());
        }


        // Check if maintenance Objects are empty
        if (maintenanceObjects.isEmpty()) {
            errors.add("Es muss mindestens ein Wartungsobjekt gewählt werden.");
        }

        // if there's no error, continue, otherwise
        // render the site with the errors
        if (!errors.isEmpty()) {
            model.addAttribute("errors", errors);
            model.addAttribute("task", task);
            model.addAttribute("locations", locationRepository.findAll());
            model.addAttribute("maintenanceObjects", maintenanceObjects);
            return "task-new";
        }

        task.setNodes(maintenanceObjects);

        taskRepository.save(task);
        return "redirect:/tasks";
    }

    @GetMapping("/history/{taskId}")
    public String showTask(@PathVariable("taskId") String taskId, Model model) {
        long id = Long.parseLong(taskId);
        Optional<Task> optionalTask = taskRepository.findById(id);
        if (optionalTask.isEmpty()) {
            return "redirect:/tasks";
        }
        Task task = optionalTask.get();
        model.addAttribute("task", task);
        return "task_history";
    }

}
