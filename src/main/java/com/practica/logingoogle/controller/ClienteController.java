package com.practica.logingoogle.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.net.Authenticator;

@Controller
@RequestMapping("/cliente")
public class ClienteController {

    @GetMapping("/inicio")
    public String inicio(@AuthenticationPrincipal OidcUser user, Model model) {
        model.addAttribute("nombre", user.getFullName());
        model.addAttribute("email", user.getEmail());
        model.addAttribute("foto", user.getPicture());
        model.addAttribute("claims", user.getClaims());

        return "cliente/inicio";
    }
}
