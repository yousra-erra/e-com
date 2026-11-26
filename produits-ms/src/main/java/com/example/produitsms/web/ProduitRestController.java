package com.example.produitsms.web;

import com.example.produitsms.entity.Produit;
import com.example.produitsms.repository.ProduitRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produits")
public class ProduitRestController {

    private final ProduitRepository produitRepository;

    public ProduitRestController(ProduitRepository produitRepository) {
        this.produitRepository = produitRepository;
    }
    @GetMapping
    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }
    @GetMapping("/{id}")
    public Produit getProduitById(@PathVariable Long id) {
        return produitRepository.findById(id).orElse(null);
    }
    @PostMapping
    public Produit addProduit(@RequestBody Produit produit) {
        return produitRepository.save(produit);
    }
    @PutMapping("/{id}")
    public Produit updateProduit(@PathVariable Long id,
                                 @RequestBody Produit produit) {
        return produitRepository.findById(id).map(existingProduit -> {
            existingProduit.setNom(produit.getNom());
            existingProduit.setDescription(produit.getDescription());
            existingProduit.setPrix(produit.getPrix());
            existingProduit.setQuantite(produit.getQuantite());

            return produitRepository.save(existingProduit);
        }).orElse(null);
    }
    @DeleteMapping("/{id}")
    public void deleteProduit(@PathVariable Long id) {
        produitRepository.deleteById(id);
    }
}