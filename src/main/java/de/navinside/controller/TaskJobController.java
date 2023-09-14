package de.navinside.controller;

import de.navinside.model.Task;
import de.navinside.model.Node;
import de.navinside.repository.JobRepository;
import de.navinside.repository.TaskRepository;
import de.navinside.repository.NodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TaskJobController {

    @Autowired
    TaskRepository taskRepository;

    @Autowired
    JobRepository jobRepository;

    @Autowired
    NodeRepository nodeRepository;

    @GetMapping("/tasks")
    public String showTasks(Model model) {
        model.addAttribute("tasks", taskRepository.findAll());
        return "task-list";
    }
}
