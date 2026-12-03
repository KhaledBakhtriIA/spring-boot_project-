package tn.esprit.awelproj.service;

import tn.esprit.awelproj.models.Equipement;

import java.util.List;

public interface Equipementservice {

    Equipement saveEquipement(Equipement equipement);
    void deleteEquipementById(long idequipement);

    Equipement getEquipementById(long idequipement);

    List<Equipement> getAllEquipement();




}
