package com.pharmacy.repository;

import com.pharmacy.entity.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProduitRepository extends JpaRepository<Produit, Long> {

    // Override findById to use eager fetching for detail view
    @Query("SELECT p FROM Produit p LEFT JOIN FETCH p.detailProduit LEFT JOIN FETCH p.categorie LEFT JOIN FETCH p.fournisseur LEFT JOIN FETCH p.tags WHERE p.id = :id")
    Optional<Produit> findByIdWithDetails(@Param("id") Long id);

    // Regular findAll
    List<Produit> findAll();
}