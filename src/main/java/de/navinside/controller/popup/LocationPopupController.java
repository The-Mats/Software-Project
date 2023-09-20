package de.navinside.controller.popup;

import de.navinside.model.Location;
import de.navinside.repository.LocationRepository;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;

@Controller
@RequestMapping("/popup/locations")
public class LocationPopupController {

    @Autowired
    LocationRepository locationRepository;

    @GetMapping("/edit/{id}")
    public String showEditLocationPopup(@PathVariable long id, Model model, HttpServletResponse response) {
        Optional<Location> optionalLocation = locationRepository.findById(id);

        if (optionalLocation.isEmpty()) {
            response.setStatus(404);
            return "empty";
        }

        Location location = optionalLocation.get();

        model.addAttribute("location", location);
        return "popup-location-edit";
    }

    @Transactional
    @PutMapping("/edit/{id}")
    public String putEditLocationPopup(@PathVariable long id, Model model, HttpServletResponse response, @RequestBody Map<String, String> body) {
        Optional<Location> optionalLocation = locationRepository.findById(id);
        if (optionalLocation.isEmpty()) {
            response.setStatus(404);
            return "empty";
        }

        Location location = optionalLocation.get();

        String name = body.get("name");
        String address = body.get("address");

        Collection<String> errors = new HashSet<>();

        // check if name is empty
        if (name.isEmpty()) {
            errors.add("Der Name darf nicht leer sein.");
        }

        Location existingLocation = locationRepository.findByNameIgnoreCase(name);

        // check if name is taken
        if (existingLocation != null && existingLocation.getId() != location.getId()) {
            errors.add("Ein Standort mit diesem Namen existiert bereits.");
        }

        // check if address is empty
        if (address.isEmpty()) {
            errors.add("Die Adresse darf nicht leer sein.");
        }

        if (!errors.isEmpty()) {
            model.addAttribute("errors", errors);
            model.addAttribute("location", location);
            response.setStatus(206);
            return "popup-location-edit";
        }

        location.setName(name);
        location.setAddress(address);
        response.setStatus(202);
        locationRepository.save(location);
        return "empty";
     }


}
