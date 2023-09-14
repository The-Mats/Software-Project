package de.navinside.controller;

import de.navinside.model.Job;
import de.navinside.repository.AccountRepository;
import de.navinside.repository.JobRepository;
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
public class TaskJobController {

    @Autowired
    TaskRepository taskRepository;

    @Autowired
    AccountRepository accountRepository;

    @Autowired
    JobRepository jobRepository;

    @GetMapping("/tasks")
    public String showTasks(Model model) {
        model.addAttribute("tasks", taskRepository.findAll());
        return "task-list";
    }

    @GetMapping("/tasks/new")
    public String showNewTask(Model model) {
        return "task-new";
    }

    @RequestMapping(value = "/tasks-assignment", method = RequestMethod.GET)
    public String showTasksAndAccounts(final Job job, Model model) {
        model.addAttribute("tasks", taskRepository.findAll());
        model.addAttribute("accounts", accountRepository.findAll());
        model.addAttribute("jobs", jobRepository.findAll());

        return "tasks-assignment";
    }

    @RequestMapping(value = "/tasks-assignment", method = RequestMethod.POST)
    public String jobSubmit(final Job job, final BindingResult bindingResult, final ModelMap model) {

        if (bindingResult.hasErrors()) {
            return "tasks-assignment";
        }

        jobRepository.save(job);
        //System.out.println("job: " + job.getTask().getName() + " " + job.getAssigned().getPassword());
        model.clear();
        return "redirect:/tasks-assignment";
    }

}
