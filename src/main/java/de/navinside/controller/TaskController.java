package de.navinside.controller;

import de.navinside.model.Job;
import de.navinside.model.Location;
import de.navinside.model.Node;
import de.navinside.model.Task;
import de.navinside.repository.*;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.sql.Array;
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
        model.addAttribute("tasks", taskRepository.findAll());
        model.addAttribute("groupedTasks", groupedTasks);
        return "task-list";
    }

    @GetMapping("/new")
    public String showNewTask(Model model, Task task) {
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
                if (optionalNode.isEmpty()) throw new NullPointerException("Object wasn't found in Database");

                maintenanceObjects.add(optionalNode.get());
            }
        }
        return maintenanceObjects;

    }

    @PostMapping("/new")
    public String saveTask(Task task, Model model, HttpServletRequest request) {
        Task existing_task = taskRepository.findByNameIgnoreCase(task.getName());


        // check if task with given name already exists
        // if so, load the same page with an error message
        if (existing_task != null) {
            model.addAttribute("task", task);
            model.addAttribute("nameTaken", true);
            model.addAttribute("locations", locationRepository.findAll());
            model.addAttribute("maintenanceObjects", getMaintenanceObjectsFromRequest(request));
            return "task-new";
        }

        // check if objects are in the correct location
        // redirect to the error page if there's any error
        List<Node> maintenanceObjects;
        try {
            maintenanceObjects = getMaintenanceObjectsFromRequest(request);
            for (Node maintenanceObject : maintenanceObjects) {
                if (!maintenanceObject.getLocation().equals(task.getLocation())) {
                    throw new IllegalArgumentException("Maintenance Object is not in the same location as the task");
                }
            }
        } catch (Exception e) {
            logger.error(e.getMessage());
            return "redirect:/error";
        }

        task.setNodes(maintenanceObjects);

        taskRepository.save(task);
        return "redirect:/tasks";
    }




    @RequestMapping(value = "/assignment", method = RequestMethod.GET)
    public String showTasksAndAccounts(final Job job, Model model) {
        model.addAttribute("tasks", taskRepository.findAll());
        model.addAttribute("accounts", accountRepository.findAll());
        model.addAttribute("jobs", jobRepository.findAll());

        return "tasks-assignment";
    }

    @RequestMapping(value = "/assignment", method = RequestMethod.POST)
    public String createJob(final Job job, final BindingResult bindingResult, final ModelMap model) {

        if (bindingResult.hasErrors()) {
            return "tasks-assignment";
        }

        jobRepository.save(job);
        //System.out.println("job: " + job.getTask().getName() + " " + job.getAssigned().getPassword());
        model.clear();
        return "redirect:/tasks/assignment";
    }

}
