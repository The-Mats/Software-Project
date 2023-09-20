package de.navinside.controller.popup;


import de.navinside.model.Node;
import de.navinside.model.Task;
import de.navinside.repository.NodeRepository;
import de.navinside.repository.TaskRepository;
import de.navinside.restController.util.NodeHelper;
import de.navinside.restController.web.NodeWebRestController;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.*;

@Controller
@RequestMapping("/popup/tasks")
public class TaskEditPopupController {

    @Autowired
    TaskRepository taskRepository;

    @Autowired
    NodeRepository nodeRepository;

    @Autowired
    NodeHelper nodeHelper;

    @GetMapping("/edit/{id}")
    public String showEditTaskPopup(@PathVariable long id, Model model, HttpServletResponse response) {
        Optional<Task> optionalTask = taskRepository.findById(id);

        if (optionalTask.isEmpty() /*|| !optionalTask.get().isEditable()*/) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            return "error";
        }
        Task task = optionalTask.get();

        model.addAttribute("maintenanceObjects", nodeHelper.getMaintenceObjectsByLocationIdGroupedLocal(task.getLocation().getId()));
        model.addAttribute("task", task);

        return "popup-task-edit";
    }

}
