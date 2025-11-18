package com.pharmacy.config;

import com.pharmacy.entity.*;
import com.pharmacy.repository.*;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;

@Component
public class DataLoader {

    @Autowired
    private CategorieRepository categorieRepository;

    @Autowired
    private FournisseurRepository fournisseurRepository;

    @Autowired
    private DetailProduitRepository detailProduitRepository;

    @Autowired
    private TagRepository tagRepository;

    @Autowired
    private ProduitRepository produitRepository;

    @PostConstruct
    public void init() {
        // Only load data if database is empty
        if (categorieRepository.count() == 0) {
            System.out.println("=== Loading initial data ===");
            loadData();
        } else {
            System.out.println("=== Database already has data, skipping data load ===");
        }
    }

    private void loadData() {
        System.out.println("=== Starting data load ===");

        // 1. Create Categories
        Categorie cat1 = new Categorie("Antibiotiques", "Médicaments utilisés pour traiter les infections bactériennes.");
        Categorie cat2 = new Categorie("Antalgiques", "Médicaments pour soulager la douleur.");
        Categorie cat3 = new Categorie("Vitamines", "Compléments nutritionnels et fortifiants.");
        Categorie cat4 = new Categorie("Antiseptiques", "Produits désinfectants pour usage externe.");

        categorieRepository.saveAll(Arrays.asList(cat1, cat2, cat3, cat4));
        System.out.println("Categories saved");

        // 2. Create Fournisseurs
        Fournisseur four1 = new Fournisseur("PharmaMaroc", "contact@pharmamaroc.ma", "Casablanca, Maroc");
        Fournisseur four2 = new Fournisseur("Medisup France", "info@medisup.fr", "Paris, France");
        Fournisseur four3 = new Fournisseur("Sandoz", "export@sandoz.com", "Bâle, Suisse");
        Fournisseur four4 = new Fournisseur("Cooper Pharma", "support@cooperpharma.ma", "Rabat, Maroc");

        fournisseurRepository.saveAll(Arrays.asList(four1, four2, four3, four4));
        System.out.println("Fournisseurs saved");

        // 3. Create Tags
        Tag tag1 = new Tag("Sans ordonnance");
        Tag tag2 = new Tag("Prescription obligatoire");
        Tag tag3 = new Tag("En promotion");
        Tag tag4 = new Tag("Stock limité");
        Tag tag5 = new Tag("Importé");

        tagRepository.saveAll(Arrays.asList(tag1, tag2, tag3, tag4, tag5));
        System.out.println("Tags saved");

        // 4. Create Produits FIRST (without DetailProduit initially)
        Produit prod1 = new Produit("Amoxicillinre 500mg", "Antibiotique à large spectre.",
                new BigDecimal("45.00"), "AWX500-2025", LocalDate.of(2026, 3, 10));
        prod1.setCategorie(cat1);
        prod1.setFournisseur(four1);
        prod1.setTags(Arrays.asList(tag2)); // Prescription obligatoire

        Produit prod2 = new Produit("Doliprane 500mg", "Antalgique et antipyrétique.",
                new BigDecimal("25.50"), "DLP500-2025", LocalDate.of(2025, 11, 1));
        prod2.setCategorie(cat2);
        prod2.setFournisseur(four2);
        prod2.setTags(Arrays.asList(tag1, tag3)); // Sans ordonnance, En promotion

        Produit prod3 = new Produit("Vitamine C 1000mg", "Complément pour renforcer les défenses.",
                new BigDecimal("30.00"), "VITC1000-2025", LocalDate.of(2026, 6, 15));
        prod3.setCategorie(cat3);
        prod3.setFournisseur(four3);
        prod3.setTags(Arrays.asList(tag1, tag5)); // Sans ordonnance, Importé

        Produit prod4 = new Produit("Bétadine Solution 10%", "Désinfectant pour usage externe.",
                new BigDecimal("18.00"), "BETADINE10-2025", LocalDate.of(2027, 1, 30));
        prod4.setCategorie(cat4);
        prod4.setFournisseur(four4);
        prod4.setTags(Arrays.asList(tag1, tag4)); // Sans ordonnance, Stock limité

        Produit prod5 = new Produit("Nurofen 400mg", "Soulage la douleur et la fièvre.",
                new BigDecimal("42.00"), "NURO400-2025", LocalDate.of(2026, 2, 20));
        prod5.setCategorie(cat2);
        prod5.setFournisseur(four3);
        prod5.setTags(Arrays.asList(tag1, tag5)); // Sans ordonnance, Importé

        // Save products first (without DetailProduit)
        produitRepository.saveAll(Arrays.asList(prod1, prod2, prod3, prod4, prod5));
        System.out.println("Produits saved (without details)");

        // 5. NOW create and associate DetailProduit with existing products
        DetailProduit det1 = new DetailProduit("Sanofi", "France", "Amoxicillinre trihydratée 500 mg", "500 mg", "Infections ORL et respiratoires");
        DetailProduit det2 = new DetailProduit("Bayer", "Allemagne", "Paracétanol 500 mg", "500 mg", "Douleurs légères à modérées, fièvre");
        DetailProduit det3 = new DetailProduit("Pfizer", "États-Unis", "Vitamine C 1000 mg", "1000 mg", "Renforcement immunitaire");
        DetailProduit det4 = new DetailProduit("Johnson & Johnson", "Maroc", "Povidone iodée 10%", "10%", "Désinfection des plaies");
        DetailProduit det5 = new DetailProduit("GSK", "Royaume-Uni", "Ibuprofène 400 mg", "400 mg", "Inflammations et douleurs musculaires");

        // Associate details with products
        prod1.setDetailProduit(det1);
        prod2.setDetailProduit(det2);
        prod3.setDetailProduit(det3);
        prod4.setDetailProduit(det4);
        prod5.setDetailProduit(det5);

        // Save products again (now with details)
        produitRepository.saveAll(Arrays.asList(prod1, prod2, prod3, prod4, prod5));
        System.out.println("Produits saved (with details)");

        System.out.println("=== Sample data loaded successfully! ===");
        System.out.println("Categories: " + categorieRepository.count());
        System.out.println("Fournisseurs: " + fournisseurRepository.count());
        System.out.println("Produits: " + produitRepository.count());
        System.out.println("Tags: " + tagRepository.count());
        System.out.println("DetailProduits: " + detailProduitRepository.count());
    }
}