package com.pharmacy.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/caissier")
@PreAuthorize("hasRole('CAISSIER')")
public class CaissierController {

    @GetMapping("/dashboard")
    public String caissierDashboard(Model model) {
        model.addAttribute("pageTitle", "Tableau de Bord - Caissier");
        return "caissier/dashboard";
    }

    // Redirect to existing produits pages
    @GetMapping("/ventes")
    public String manageVentes() {
        return "redirect:/produits";
    }
}