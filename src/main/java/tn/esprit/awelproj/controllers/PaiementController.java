package tn.esprit.awelproj.controllers;

import org.springframework.web.bind.annotation.*;
import tn.esprit.awelproj.models.Paiement;
import tn.esprit.awelproj.service.Paiementservice;

import java.util.List;

@RestController
@RequestMapping("/paiement")
public class PaiementController {
    private final Paiementservice paiementservice;

    public PaiementController(Paiementservice paiementservice) {
        this.paiementservice = paiementservice;
    }
    @PostMapping("/ajouterpaiement")
    public void ajouterPaiement(@RequestBody Paiement paiement) {
        paiementservice.savePaiement(paiement);
    }
    @DeleteMapping("/deletepaiement/{id}")
    public void deletePaiement(@PathVariable Long id) {
        paiementservice.deletePaiementById(id);
    }
    @GetMapping("/getById/{id}")
    public Paiement getPaiementById(@PathVariable("id") long id) {
        return paiementservice.getPaiementById(id);
    }
    @GetMapping
    public List<Paiement> getAllPaiements() {
        return paiementservice.getallPaiement();
    }
}
