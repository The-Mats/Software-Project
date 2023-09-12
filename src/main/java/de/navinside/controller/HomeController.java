package de.navinside.controller;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Value("${home.welcome}")
    private String message;


    @GetMapping("/")
    public String showHome(Model model) {
        model.addAttribute("message", message);
        return "home";
    }


}
