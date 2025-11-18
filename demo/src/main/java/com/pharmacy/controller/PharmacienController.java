package com.pharmacy.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/pharmacien")
@PreAuthorize("hasRole('PHARMACIEN')")
public class PharmacienController {

    @GetMapping("/dashboard")
    public String pharmacienDashboard(Model model) {
        model.addAttribute("pageTitle", "Tableau de Bord - Pharmacien");
        return "pharmacien/dashboard";
    }

    // Redirect to existing produits pages
    @GetMapping("/medicaments")
    public String viewMedicaments() {
        return "redirect:/produits";
    }

    @GetMapping("/stock")
    public String manageStock() {
        return "redirect:/produits";
    }
}