package tn.esprit.awelproj.service;

import tn.esprit.awelproj.dto.VehiculeDTO;
import tn.esprit.awelproj.models.Vehicule;
import java.math.BigDecimal;
import java.util.List;

public interface Vehiculeservice {

    Vehicule creerVehicule(VehiculeDTO dto);
    void deleteVehicule(long vehicule);
    Vehicule getVehiculeById(long idVehicule);

    List<Vehicule> getallVehicule();

    List<Vehicule> rechercherParMarque(String marque);
    List<Vehicule> rechercherParMarqueEtTarifInferieur(String marque, BigDecimal tarif);
    List<Vehicule> rechercherParAgence(String nomAgence);
    List<Vehicule> rechercherMarqueContenant(String mot);
    boolean existeParImmatriculation(String immatriculation);
    List<Vehicule> tarifInferieur(BigDecimal tarif);
    List<Vehicule> triesParTarifDecroissant();
    List<Vehicule> marqueTarifSuperieur(String marque, BigDecimal tarif);
    List<Vehicule> marqueOuModele(String marque, String modele);
    List<Vehicule> disponiblesTriesParTarif();




}
