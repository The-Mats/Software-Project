package de.navinside.controller;

import de.navinside.model.Job;
import de.navinside.model.Task;
import de.navinside.repository.AccountRepository;
import de.navinside.repository.JobRepository;
import de.navinside.repository.LocationRepository;
import de.navinside.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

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
