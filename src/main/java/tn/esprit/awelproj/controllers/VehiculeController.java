package tn.esprit.awelproj.controllers;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.awelproj.dto.VehiculeDTO;
import tn.esprit.awelproj.models.StatutVehicule;
import tn.esprit.awelproj.models.Vehicule;
import tn.esprit.awelproj.repository.VehiculeReposietory;
import tn.esprit.awelproj.service.Vehiculeservice;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/vehicule")
public class VehiculeController {

    private final Vehiculeservice vehiculeservice;
    private final VehiculeReposietory vehiculeReposietory;

    public VehiculeController(Vehiculeservice vehiculeservice,
                              VehiculeReposietory vehiculeReposietory) {
        this.vehiculeservice = vehiculeservice;
        this.vehiculeReposietory = vehiculeReposietory;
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

    // ===== NOUVEAUTÉS =====

    @GetMapping("/marque/{marque}")
    public List<Vehicule> rechercherParMarque(@PathVariable String marque) {
        return vehiculeReposietory.rechercherParMarque(marque);
    }

    @GetMapping("/marque-tarif")
    public List<Vehicule> rechercherParMarqueEtTarif(@RequestParam String marque,
                                                     @RequestParam BigDecimal tarif) {
        return vehiculeReposietory.rechercherParMarqueEtTarif(marque, tarif);
    }

    @GetMapping("/agence/{nom}")
    public List<Vehicule> rechercherVehiculesParAgence(@PathVariable String nom) {
        return vehiculeReposietory.rechercherVehiculesParAgence(nom);
    }

    // 1
    @GetMapping("/marque-contient/{mot}")
    public List<Vehicule> marqueContient(@PathVariable String mot) {
        return vehiculeReposietory.rechercherMarqueContenant(mot);
    }

    // 2
    @GetMapping("/existe")
    public boolean existeParImmatriculation(@RequestParam String immatriculation) {
        return vehiculeReposietory.existeParImmatriculation(immatriculation);
    }

    // 3
    @GetMapping("/tarif-inferieur")
    public List<Vehicule> tarifInferieur(@RequestParam BigDecimal tarif) {
        return vehiculeReposietory.vehiculesTarifInferieur(tarif);
    }

    // 4
    @GetMapping("/tries-tarif-decroissant")
    public List<Vehicule> triesTarifDecroissant() {
        return vehiculeReposietory.vehiculesTriesTarifDecroissant();
    }

    // 5
    @GetMapping("/marque-tarif-superieur")
    public List<Vehicule> marqueTarifSuperieur(@RequestParam String marque,
                                               @RequestParam BigDecimal tarif) {
        return vehiculeReposietory.vehiculesMarqueTarifSuperieur(marque, tarif);
    }

    // 6
    @GetMapping("/marque-ou-modele")
    public List<Vehicule> marqueOuModele(@RequestParam String marque,
                                         @RequestParam String modele) {
        return vehiculeReposietory.vehiculesParMarqueOuModele(marque, modele);
    }

    // 7
    @GetMapping("/disponibles-tries-tarif")
    public List<Vehicule> disponiblesTriesTarif() {
        return vehiculeReposietory.vehiculesParStatutTriesTarifCroissant(StatutVehicule.DISPONIBLE);
    }
}