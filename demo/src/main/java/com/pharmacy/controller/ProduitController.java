package com.pharmacy.controller;

import com.pharmacy.entity.Produit;
import com.pharmacy.repository.ProduitRepository;
import com.pharmacy.repository.CategorieRepository;
import com.pharmacy.repository.FournisseurRepository;
import com.pharmacy.repository.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/produits")
public class ProduitController {

    @Autowired
    private ProduitRepository produitRepository;

    @Autowired
    private CategorieRepository categorieRepository;

    @Autowired
    private FournisseurRepository fournisseurRepository;

    @Autowired
    private TagRepository tagRepository;

    // Display all products - Accessible to all authenticated users
    @GetMapping
    public String listProduits(Model model) {
        System.out.println("=== ProduitController.listProduits() CALLED ===");
        List<Produit> produits = produitRepository.findAll();
        System.out.println("Found " + produits.size() + " products");

        for (Produit p : produits) {
            System.out.println("Product: " + p.getNom() + ", Category: " +
                    (p.getCategorie() != null ? p.getCategorie().getNom() : "null"));
        }

        model.addAttribute("produits", produits);
        return "produits/list";
    }

    // Display product details - Accessible to all authenticated users
    @GetMapping("/{id}")
    public String viewProduit(@PathVariable Long id, Model model) {
        try {
            System.out.println("=== Loading product details for ID: " + id + " ===");

            // Use regular findById first, then manually initialize relationships
            Produit produit = produitRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Produit non trouvé id: " + id));

            System.out.println("=== Product found: " + produit.getNom() + " ===");

            // Manually check and log relationships
            if (produit.getCategorie() != null) {
                System.out.println("=== Categorie: " + produit.getCategorie().getNom() + " ===");
            } else {
                System.out.println("=== Categorie: NULL ===");
            }

            if (produit.getDetailProduit() != null) {
                System.out.println("=== DetailProduit: " + produit.getDetailProduit().getFabricant() + " ===");
            } else {
                System.out.println("=== DetailProduit: NULL ===");
            }

            if (produit.getFournisseur() != null) {
                System.out.println("=== Fournisseur: " + produit.getFournisseur().getNom() + " ===");
            } else {
                System.out.println("=== Fournisseur: NULL ===");
            }

            model.addAttribute("produit", produit);
            return "produits/view";

        } catch (Exception e) {
            System.out.println("=== ERROR loading product: " + e.getMessage() + " ===");
            e.printStackTrace();
            model.addAttribute("error", "Erreur: " + e.getMessage());
            return "redirect:/produits";
        }
    }

    // Show create product form - Only ADMIN and PHARMACIEN can create
    @GetMapping("/new")
    @PreAuthorize("hasAnyRole('ADMIN', 'PHARMACIEN')")
    public String showCreateForm(Model model) {
        model.addAttribute("produit", new Produit());
        model.addAttribute("categories", categorieRepository.findAll());
        model.addAttribute("fournisseurs", fournisseurRepository.findAll());
        model.addAttribute("tags", tagRepository.findAll());
        return "produits/form";
    }

    // Show edit product form - Only ADMIN and PHARMACIEN can edit
    @GetMapping("/edit/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'PHARMACIEN')")
    public String showEditForm(@PathVariable Long id, Model model) {
        Produit produit = produitRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Produit non trouvé id: " + id));
        model.addAttribute("produit", produit);
        model.addAttribute("categories", categorieRepository.findAll());
        model.addAttribute("fournisseurs", fournisseurRepository.findAll());
        model.addAttribute("tags", tagRepository.findAll());
        return "produits/form";
    }

    // Handle product form submission - Only ADMIN and PHARMACIEN can save
    @PostMapping("/save")
    @PreAuthorize("hasAnyRole('ADMIN', 'PHARMACIEN')")
    public String saveProduit(@ModelAttribute Produit produit) {
        produitRepository.save(produit);
        return "redirect:/produits";
    }

    // Delete product - Only ADMIN can delete
    @GetMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteProduit(@PathVariable Long id) {
        produitRepository.deleteById(id);
        return "redirect:/produits";
    }
}