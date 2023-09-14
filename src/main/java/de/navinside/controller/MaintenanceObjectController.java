package de.navinside.controller;

import de.navinside.model.Node;
import de.navinside.repository.NodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Optional;

@Controller
@RequestMapping("/maintenance-objects")
public class MaintenanceObjectController {

    @Autowired
    NodeRepository nodeRepository;

    @GetMapping("/{id}")
    public String showMaintenancenObject(Model model, @PathVariable Long id) {
        Optional<Node> maintenanceObject = nodeRepository.findById(id);
        if (maintenanceObject.isPresent() && maintenanceObject.get().isMaintenanceObject()) {
            model.addAttribute("object", maintenanceObject.get());
            return "maintenance-object";
        } else {
            return "redirect:/error?objectNotFound";
        }

    }

}
