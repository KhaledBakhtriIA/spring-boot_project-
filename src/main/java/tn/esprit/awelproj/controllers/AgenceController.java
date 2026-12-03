package tn.esprit.awelproj.controllers;

import org.springframework.web.bind.annotation.*;
import tn.esprit.awelproj.models.Agence;
import tn.esprit.awelproj.service.Agenceservice;

import java.util.List;

@RestController
@RequestMapping("/agence")
public class AgenceController {
    private final Agenceservice agenceservice;

    public AgenceController(Agenceservice agenceservice) {
        this.agenceservice = agenceservice;
    }
    @PostMapping("/ajouteragence")
    public void ajouterAgence(@RequestBody Agence agence) {
        agenceservice.saveAgence(agence);
    }
    @DeleteMapping("/deleteagence/{id}")
    public void deleteAgence(@PathVariable Long id) {
        agenceservice.deleteAgence(id);
    }
    @GetMapping("/getById/{id}")
    public Agence getAgenceById(@PathVariable("id") long id) {
        return agenceservice.getAgenceById(id);
    }
    @GetMapping
    public List<Agence> getAllAgences() {
        return agenceservice.getallAgence();
    }
}
