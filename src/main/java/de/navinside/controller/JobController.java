package de.navinside.controller;

import de.navinside.model.Job;
import de.navinside.model.Task;
import de.navinside.repository.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/jobs")
public class JobController {@Autowired
    TaskRepository taskRepository;

    @Autowired
    AccountRepository accountRepository;

    @Autowired
    JobRepository jobRepository;

    @Autowired
    LocationRepository locationRepository;

    @Autowired
    NodeRepository nodeRepository;

    @RequestMapping(value = "", method = RequestMethod.GET)
    public String showTasksAndAccounts(final Job job, Model model) {
        model.addAttribute("jobs", jobRepository.findAll());
        return "list_jobs";
    }

    @RequestMapping(value = "/new", method = RequestMethod.GET)
    public String showTasksAndAccountsNew(final Job job, Model model) {
        List<Task> openTasks = taskRepository.findAll().stream().filter(Task::isEditable).toList();
        model.addAttribute("tasks", openTasks);
        model.addAttribute("accounts", accountRepository.findAll());
        model.addAttribute("jobs", jobRepository.findAll());
        return "new_job";
    }

    @RequestMapping(value = "/new", method = RequestMethod.POST)
    public String createJob(@Valid Job job, final BindingResult bindingResult, final ModelMap model) {

        if (bindingResult.hasErrors() || !job.getTask().isEditable()) {
            List<Task> openTasks = taskRepository.findAll().stream().filter(Task::isEditable).toList();
            model.addAttribute("tasks", openTasks);
            model.addAttribute("accounts", accountRepository.findAll());
            model.addAttribute("jobs", jobRepository.findAll());
            if (job.getTask() != null && !job.getTask().isEditable()) {
                model.addAttribute("errorMessage", "Der Auftrag ist bereits zugewiesen.");
            }
            return "new_job";
        }

        jobRepository.save(job);

        return "redirect:/jobs";
    }

    @RequestMapping(value = "/delete", method = RequestMethod.GET)
    public String deleteJob(@RequestParam(name = "jobId") String jobId, Model model) {
        Job job = jobRepository.findById(Long.parseLong(jobId)).get();
        jobRepository.delete(job);
        return "redirect:/jobs";
    }

        
}
