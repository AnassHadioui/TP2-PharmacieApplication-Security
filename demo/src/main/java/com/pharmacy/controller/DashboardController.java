package com.pharmacy.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        if (authentication != null && authentication.isAuthenticated()) {
            String username = authentication.getName();
            String role = authentication.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .findFirst()
                    .orElse("ROLE_USER");

            model.addAttribute("username", username);
            model.addAttribute("role", role);

            // Redirect based on role
            if (role.equals("ROLE_ADMIN")) {
                return "redirect:/admin/dashboard";
            } else if (role.equals("ROLE_PHARMACIEN")) {
                return "redirect:/pharmacien/dashboard";
            } else if (role.equals("ROLE_CAISSIER")) {
                return "redirect:/caissier/dashboard";
            } else if (role.equals("ROLE_CLIENT")) {
                return "redirect:/client/dashboard";
            }
        }
        return "redirect:/";
    }
}