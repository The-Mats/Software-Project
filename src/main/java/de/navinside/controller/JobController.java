package de.navinside.controller;
import de.navinside.model.Job;
import de.navinside.model.Location;
import de.navinside.model.Node;
import de.navinside.model.Task;
import de.navinside.repository.*;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import jakarta.validation.Valid;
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
import org.springframework.web.bind.annotation.RequestParam;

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
        model.addAttribute("tasks", taskRepository.findAll());
        model.addAttribute("accounts", accountRepository.findAll());
        model.addAttribute("jobs", jobRepository.findAll());
        return "list_jobs";
    }

    @RequestMapping(value = "/new", method = RequestMethod.GET)
    public String showTasksAndAccountsNew(final Job job, Model model) {
        model.addAttribute("tasks", taskRepository.findAll());
        model.addAttribute("accounts", accountRepository.findAll());
        model.addAttribute("jobs", jobRepository.findAll());
        return "new_job";
    }

    @RequestMapping(value = "/new", method = RequestMethod.POST)
    public String createJob(@Valid Job job, final BindingResult bindingResult, final ModelMap model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("tasks", taskRepository.findAll());
            model.addAttribute("accounts", accountRepository.findAll());
            model.addAttribute("jobs", jobRepository.findAll());
        return "new_job";
        }

        jobRepository.save(job);
        //System.out.println("job: " + job.getTask().getName() + " " + job.getAssigned().getPassword());
        model.clear();
        return "redirect:/jobs";
    }

    @RequestMapping(value = "/delete", method = RequestMethod.GET)
    public String deleteJob(@RequestParam(name = "jobId") String jobId, Model model) {
        Job job = jobRepository.findById(Long.parseLong(jobId)).get();
        jobRepository.delete(job);
        return "redirect:/jobs";
    }

        
}
