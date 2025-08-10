package com.barry.produits.repos;


import org.springframework.data.jpa.repository.JpaRepository;

import com.barry.produits.entities.Categorie;

public interface CategorieRepository extends JpaRepository<Categorie, Long>{
}
