package com.barry.produits.entities; 
 
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity; 
import jakarta.persistence.GeneratedValue; 
import jakarta.persistence.GenerationType; 
import jakarta.persistence.Id; 
import jakarta.persistence.OneToMany;
import lombok.Data;


@Data
@Entity 
public class Categorie { 
 @Id 
 @GeneratedValue(strategy = GenerationType.IDENTITY) 
 private Long idCat; 
 private String nomCat; 
 private String descriptionCat; 
  
 @OneToMany(mappedBy = "categorie") 
 @JsonIgnore
 private List<Produit> produits;
 
} 