package com.barry.produits;

import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;

import com.barry.produits.entities.Categorie;
import com.barry.produits.entities.Produit;
import com.barry.produits.repos.ProduitRepository;
import com.barry.produits.service.ProduitService;

@SpringBootTest
class ProduitsApplicationTests {
	@Autowired
	private ProduitRepository produitRepository;
	private ProduitService produitService;

	@Test
	public void testCreateProduit() {
		Produit prod = new Produit("PC Dell", 2200.500, new Date());
		produitRepository.save(prod);
	}

	@Test
	public void testFindProduit() {
		Produit p = produitRepository.findById(1L).get();
		System.out.println(p);
	}

	@Test
	public void testUpdateProduit() {
		Produit p = produitRepository.findById(1L).get();
		p.setPrixProduit(1000.0);
		produitRepository.save(p);
	}

	@Test
	public void testDeleteProduit() {
		produitRepository.deleteById(1L);
		;

	}

	@Test
	public void testListerTousProduits() {
		List<Produit> prods = produitRepository.findAll();
		for (Produit p : prods) {
			System.out.println(p);
		}
	}

	@Test
	public void testFindByNomProduitContains() {
		Page<Produit> prods = produitService.getAllProduitsParPage(0, 3);
		System.out.println(prods.getSize());
		System.out.println(prods.getTotalElements());
		System.out.println(prods.getTotalPages());
		prods.getContent().forEach(p -> {
			System.out.println(p.toString());
		});
	}

	@Test
	public void testFindProduitByNom() {
		List<Produit> prods = produitRepository.findByNomProduit("PC Asus");
		for (Produit produit : prods) {
			System.out.println(produit);
		}
	}
	
	@Test
	public void testFindProduitByNomContains() {
		List<Produit> prods = produitRepository.findByNomProduitContains("I");
		for (Produit produit : prods) {
			System.out.println(produit);
		}
	}
	
	@Test
	public void testFindByNomPrix() {
		List<Produit> prods = produitRepository.findByNomPrix("PC Dell", 2500.0);
		for (Produit produit : prods) {
			System.out.println(produit);
		}
	}
	
	@Test
	public void testFindByCategorie() {
		Categorie cat = new Categorie();
		cat.setIdCat(2L);
		List<Produit> prods = produitRepository.findByCategorie(cat);
		for (Produit produit : prods) {
			System.out.println(produit);
		}
	}
	
	@Test
	public void testFindByCategorieIdCat() {
		
		List<Produit> prods = produitRepository.findByCategorieIdCat(1L);
		for (Produit produit : prods) {
			System.out.println(produit);
		}
	}
	
	@Test
	public void testFindByOrderByNomProduit() {
		
		List<Produit> prods = produitRepository.findByOrderByNomProduitAsc();
		for (Produit produit : prods) {
			System.out.println(produit);
		}
	}
	
	@Test
	public void testTrierProduitsNomsPrix() {
		
		List<Produit> prods = produitRepository.trierProduitsNomsPrix();
		for (Produit produit : prods) {
			System.out.println(produit);
		}
	}
}