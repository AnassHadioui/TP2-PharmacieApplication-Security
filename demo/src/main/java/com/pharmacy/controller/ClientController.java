package com.pharmacy.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/client")
@PreAuthorize("hasRole('CLIENT')")
public class ClientController {

    @GetMapping("/dashboard")
    public String clientDashboard(Model model) {
        model.addAttribute("pageTitle", "Tableau de Bord - Client");
        return "client/dashboard";
    }

    // Redirect to existing produits pages
    @GetMapping("/medicaments")
    public String viewMedicaments() {
        return "redirect:/produits";
    }
}