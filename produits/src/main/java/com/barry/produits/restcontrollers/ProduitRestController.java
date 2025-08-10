package com.barry.produits.restcontrollers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.barry.produits.entities.Produit;
import com.barry.produits.service.ProduitService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ProduitRestController {
	@Autowired
	ProduitService produitService;
	
	@GetMapping
	public List<Produit> getAllProduits(){
		return produitService.getAllProduits();
	}
	
	@GetMapping("/{id}")
	public Produit getProduitById(@PathVariable("id") Long id) {
		return produitService.getProduit(id);
	}
	
	@PostMapping
	public Produit createProduit(@RequestBody Produit produit) {
		return produitService.saveProduit(produit);
	}
	
	@PutMapping
	public Produit updateProduit(@RequestBody Produit produit) {
		return produitService.updateProduit(produit);
	}
	
	/*@DeleteMapping
	public void deleteProduit(@RequestBody Produit produit) {
		produitService.deleteProduit(produit);
	}*/
	
	@DeleteMapping("/{id}")
	public void deleteByIdProduit(@PathVariable("id") Long id) {
		produitService.deleteProduitById(id);
	}
	
	@GetMapping("/prodscat/{idCat}")
	public List<Produit> getAllProduitByIdCat(@PathVariable("idCat") Long idCat){
		return produitService.findByCategorieIdCat(idCat);
	}
}
