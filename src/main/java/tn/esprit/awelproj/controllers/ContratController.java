package tn.esprit.awelproj.controllers;

import org.springframework.web.bind.annotation.*;
import tn.esprit.awelproj.models.Contrat;
import tn.esprit.awelproj.service.Contratservice;

import java.util.List;

@RestController
@RequestMapping("/contrat")
public class ContratController {
    private final Contratservice contratservice;

    public ContratController(Contratservice contratservice) {
        this.contratservice = contratservice;
    }
    @PostMapping("/ajoutercontrat")
    public void ajouterContrat(@RequestBody Contrat contrat) {
        contratservice.saveContrat(contrat);
    }
    @DeleteMapping("/deletecontrat/{id}")
    public void deleteContrat(@PathVariable Long id) {
        contratservice.deleteContratById(id);
    }
    @GetMapping("/getById/{id}")
    public Contrat getContratById(@PathVariable("id") long id) {
        return contratservice.getContratById(id);
    }
    @GetMapping
    public List<Contrat> getAllContrats() {
        return contratservice.getallContrat();
    }
}
