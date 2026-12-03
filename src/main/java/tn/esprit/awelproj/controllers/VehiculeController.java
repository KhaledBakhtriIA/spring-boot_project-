package tn.esprit.awelproj.controllers;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.awelproj.dto.VehiculeDTO;
import tn.esprit.awelproj.models.Vehicule;
import tn.esprit.awelproj.service.Vehiculeservice;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/vehicule")
public class VehiculeController {

    private final Vehiculeservice vehiculeservice;

    public VehiculeController(Vehiculeservice vehiculeservice) {
        this.vehiculeservice = vehiculeservice;
    }

    @PostMapping("/ajoutervehicule")
    public ResponseEntity<Vehicule> ajouterVehicule(@Valid @RequestBody VehiculeDTO dto) {
        Vehicule cree = vehiculeservice.creerVehicule(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(cree);
    }

    @DeleteMapping("/deletevehicule/{id}")
    public void deleteVehicule(@PathVariable Long id) {
        vehiculeservice.deleteVehicule(id);
    }

    @GetMapping("/getById/{id}")
    public Vehicule getVehiculeById(@PathVariable("id") long id) {
        return vehiculeservice.getVehiculeById(id);
    }

    @GetMapping
    public List<Vehicule> getAllVehicules() {
        return vehiculeservice.getallVehicule();
    }

    @GetMapping("/marque/{marque}")
    public List<Vehicule> rechercherParMarque(@PathVariable String marque) {
        return vehiculeservice.rechercherParMarque(marque);
    }

    @GetMapping("/marque-tarif")
    public List<Vehicule> rechercherParMarqueEtTarif(@RequestParam String marque,
                                                     @RequestParam BigDecimal tarif) {
        return vehiculeservice.rechercherParMarqueEtTarifInferieur(marque, tarif);
    }

    @GetMapping("/agence/{nom}")
    public List<Vehicule> rechercherVehiculesParAgence(@PathVariable String nom) {
        return vehiculeservice.rechercherParAgence(nom);
    }

    @GetMapping("/marque-contient/{mot}")
    public List<Vehicule> marqueContient(@PathVariable String mot) {
        return vehiculeservice.rechercherMarqueContenant(mot);
    }

    @GetMapping("/existe")
    public boolean existeParImmatriculation(@RequestParam String immatriculation) {
        return vehiculeservice.existeParImmatriculation(immatriculation);
    }

    @GetMapping("/tarif-inferieur")
    public List<Vehicule> tarifInferieur(@RequestParam BigDecimal tarif) {
        return vehiculeservice.tarifInferieur(tarif);
    }

    @GetMapping("/tries-tarif-decroissant")
    public List<Vehicule> triesTarifDecroissant() {
        return vehiculeservice.triesParTarifDecroissant();
    }

    @GetMapping("/marque-tarif-superieur")
    public List<Vehicule> marqueTarifSuperieur(@RequestParam String marque,
                                               @RequestParam BigDecimal tarif) {
        return vehiculeservice.marqueTarifSuperieur(marque, tarif);
    }

    @GetMapping("/marque-ou-modele")
    public List<Vehicule> marqueOuModele(@RequestParam String marque,
                                         @RequestParam String modele) {
        return vehiculeservice.marqueOuModele(marque, modele);
    }

    @GetMapping("/disponibles-tries-tarif")
    public List<Vehicule> disponiblesTriesTarif() {
        return vehiculeservice.disponiblesTriesParTarif();
    }
}
