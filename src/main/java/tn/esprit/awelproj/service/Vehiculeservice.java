package tn.esprit.awelproj.service;

import tn.esprit.awelproj.dto.VehiculeDTO;
import tn.esprit.awelproj.models.Vehicule;
import java.util.List;

public interface Vehiculeservice {

    Vehicule creerVehicule(VehiculeDTO dto);
    void deleteVehicule(long vehicule);
    Vehicule getVehiculeById(long idVehicule);

    List<Vehicule> getallVehicule();




}
