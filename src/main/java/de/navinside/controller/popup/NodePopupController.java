package de.navinside.controller.popup;

import de.navinside.model.Location;
import de.navinside.model.Node;
import de.navinside.repository.NodeRepository;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;

@Controller
@RequestMapping("/popup/maintenance-objects")
public class NodePopupController {

    @Autowired
    NodeRepository nodeRepository;

    @GetMapping("/edit/{id}")
    public String showEditMaintenanceObjectPopup(@PathVariable long id, Model model, HttpServletResponse response) {
        Optional<Node> optionalNode = nodeRepository.findById(id);
        if (optionalNode.isEmpty() || !optionalNode.get().isMaintenanceObject()) {
            response.setStatus(404);
            return "empty";
        }

        Node maintenanceObject = optionalNode.get();

        if (!maintenanceObject.isEditable()) {
            response.setStatus(403);
            return "empty";
        }

        model.addAttribute("maintenanceObject", maintenanceObject);
        return "popup-object-edit";
    }

    @PutMapping("/edit/{id}")
    public String putEditMaintenanceObjectPopup(@PathVariable long id, Model model, HttpServletResponse response, @RequestBody Map<String, String> body) {
        Optional<Node> optionalNode = nodeRepository.findById(id);
        if (optionalNode.isEmpty() || !optionalNode.get().isMaintenanceObject()) {
            response.setStatus(404);
            return "empty";
        }

        Node maintenanceObject = optionalNode.get();

        String name = body.get("name");

        Collection<String> errors = new HashSet<>();

        // check if name is empty
        if (name.isEmpty()) {
            errors.add("Der Name darf nicht leer sein.");
        }

        if (!errors.isEmpty()) {
            model.addAttribute("errors", errors);
            model.addAttribute("maintenanceObject", maintenanceObject);
            response.setStatus(206);
            return "popup-object-edit";
        }

        maintenanceObject.setName(name);
        response.setStatus(202);
        nodeRepository.save(maintenanceObject);
        return "empty";
    }



}
