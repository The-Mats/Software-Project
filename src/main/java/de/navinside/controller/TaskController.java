package de.navinside.controller;

import de.navinside.model.Job;
import de.navinside.model.Node;
import de.navinside.model.Task;
import de.navinside.repository.*;
import jakarta.servlet.http.HttpServletRequest;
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
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Optional;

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

    @GetMapping("")
    public String showTasks(Model model) {
        model.addAttribute("tasks", taskRepository.findAll());
        return "task-list";
    }

    @GetMapping("/new")
    public String showNewTask(Model model, Task task) {
        model.addAttribute("locations", locationRepository.findAll());
        return "task-new";
    }

    @PostMapping("/new")
    public String saveTask(Task task, Model model, HttpServletRequest request) {
        System.out.println(task.getName() + " " + task.getLocation().getName());

        Enumeration<String> parameterNames = request.getParameterNames();

        List<Node> maintenanceObjects = new ArrayList<>();

        while (parameterNames.hasMoreElements()) {
            String parameterName = parameterNames.nextElement();
            if (!parameterName.startsWith("object")) {
                continue;
            }
            try {
                long id = Long.parseLong(request.getParameter(parameterName));
                Optional<Node> optionalNode = nodeRepository.findById(id);
                if (optionalNode.isEmpty()) {
                    return "redirect:/error";
                }
                maintenanceObjects.add(optionalNode.get());
            } catch (Exception e) {
                return "redirect:/error";
            }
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
    public String jobSubmit(final Job job, final BindingResult bindingResult, final ModelMap model) {

        if (bindingResult.hasErrors()) {
            return "tasks-assignment";
        }

        jobRepository.save(job);
        //System.out.println("job: " + job.getTask().getName() + " " + job.getAssigned().getPassword());
        model.clear();
        return "redirect:/tasks/assignment";
    }

}
