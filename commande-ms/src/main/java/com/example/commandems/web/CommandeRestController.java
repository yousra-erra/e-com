package com.example.commandems.web;

import com.example.commandems.entity.Commande;
import com.example.commandems.repository.CommandeRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/commandes")
public class CommandeRestController {

    private final CommandeRepository commandeRepository;

    public CommandeRestController(CommandeRepository commandeRepository) {
        this.commandeRepository = commandeRepository;
    }
    @GetMapping
    public List<Commande> getAllCommandes() {
        return commandeRepository.findAll();
    }
    @GetMapping("/{id}")
    public Commande getCommandeById(@PathVariable Long id) {
        return commandeRepository.findById(id).orElse(null);
    }
    @PostMapping
    public Commande addCommande(@RequestBody Commande commande) {
        return commandeRepository.save(commande);
    }
    @PutMapping("/{id}")
    public Commande updateCommande(@PathVariable Long id,
                                   @RequestBody Commande commande) {
        return commandeRepository.findById(id).map(existingCommande -> {
            existingCommande.setClientId(commande.getClientId());
            existingCommande.setProduitId(commande.getProduitId());
            existingCommande.setQuantite(commande.getQuantite());
            existingCommande.setPrixTotal(commande.getPrixTotal());

            return commandeRepository.save(existingCommande);
        }).orElse(null);
    }

    // Supprimer une commande
    @DeleteMapping("/{id}")
    public void deleteCommande(@PathVariable Long id) {
        commandeRepository.deleteById(id);
    }
}