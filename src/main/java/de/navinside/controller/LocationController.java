package de.navinside.controller;

import de.navinside.repository.LocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LocationController {

    @Autowired
    LocationRepository locationRepository;


    @GetMapping("/locations")
    public String showLocationList(Model model) {
        model.addAttribute("locations", locationRepository.findAll());
        return "locations-list";
    }




}
