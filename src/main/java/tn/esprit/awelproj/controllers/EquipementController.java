package tn.esprit.awelproj.controllers;

import org.springframework.web.bind.annotation.*;
import tn.esprit.awelproj.models.Equipement;
import tn.esprit.awelproj.service.Equipementservice;

import java.util.List;

@RestController
@RequestMapping("/equipement")
public class EquipementController {
    private final Equipementservice equipementservice;

    public EquipementController(Equipementservice equipementservice) {
        this.equipementservice = equipementservice;
    }
    @PostMapping("/ajouterequipement")
    public void ajouterEquipement(@RequestBody Equipement equipement) {
        equipementservice.saveEquipement(equipement);
    }
    @DeleteMapping("/deleteequipement/{id}")
    public void deleteEquipement(@PathVariable Long id) {
        equipementservice.deleteEquipementById(id);
    }
    @GetMapping("/getById/{id}")
    public Equipement getEquipementById(@PathVariable("id") long id) {
        return equipementservice.getEquipementById(id);
    }
    @GetMapping
    public List<Equipement> getAllEquipements() {
        return equipementservice.getAllEquipement();
    }
}
