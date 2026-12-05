package com.practica.logingoogle.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String inicio(Authentication auth) {
        return auth == null ? "redirect:/login" : "redirect:/cliente/inicio";
    }

    @GetMapping("/login")
    public String login() { return "login"; }
}
