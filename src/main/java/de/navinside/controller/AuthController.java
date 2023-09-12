package de.navinside.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

public class AuthController {

    @GetMapping("/login")
    public String showLogin(Model model) {
        return "login";
    }

}
