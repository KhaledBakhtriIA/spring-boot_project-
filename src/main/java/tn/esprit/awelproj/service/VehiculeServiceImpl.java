package tn.esprit.awelproj.service;

import org.springframework.stereotype.Service;
import tn.esprit.awelproj.dto.VehiculeDTO;
import tn.esprit.awelproj.exception.ResourceNotFoundException;
import tn.esprit.awelproj.models.Agence;
import tn.esprit.awelproj.models.Equipement;
import tn.esprit.awelproj.models.StatutVehicule;
import tn.esprit.awelproj.models.Vehicule;
import tn.esprit.awelproj.repository.AgenceRepository;
import tn.esprit.awelproj.repository.EquipementReposietory;
import tn.esprit.awelproj.repository.VehiculeReposietory;

import java.math.BigDecimal;
import java.util.List;

@Service
public class VehiculeServiceImpl implements Vehiculeservice {

    private final VehiculeReposietory vehiculeReposietory;
    private final AgenceRepository agenceRepository;
    private final EquipementReposietory equipementReposietory;

    public VehiculeServiceImpl(VehiculeReposietory vehiculeReposietory,
                               AgenceRepository agenceRepository,
                               EquipementReposietory equipementReposietory) {
        this.vehiculeReposietory = vehiculeReposietory;
        this.agenceRepository = agenceRepository;
        this.equipementReposietory = equipementReposietory;
    }

    @Override
    public Vehicule creerVehicule(VehiculeDTO dto) {
        Agence agence = agenceRepository.findById(dto.getAgenceId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Agence introuvable : id=" + dto.getAgenceId()));

        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation(dto.getImmatriculation());
        vehicule.setMarque(dto.getMarque());
        vehicule.setModele(dto.getModele());
        vehicule.setCategorie(dto.getCategorie());
        vehicule.setTarifjournalier(dto.getTarifjournalier());
        vehicule.setStatut(dto.getStatut());
        vehicule.setAgence(agence);

        if (dto.getEquipementIds() != null && !dto.getEquipementIds().isEmpty()) {
            List<Equipement> equipements = equipementReposietory.findAllById(dto.getEquipementIds());
            vehicule.setEquipements(equipements);
        }
        return vehiculeReposietory.save(vehicule);
    }

    @Override
    public void deleteVehicule(long vehicule) {
        vehiculeReposietory.deleteById(vehicule);
    }

    @Override
    public Vehicule getVehiculeById(long idVehicule) {
        return vehiculeReposietory.findById(idVehicule)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Véhicule introuvable : id=" + idVehicule));
    }

    @Override
    public List<Vehicule> getallVehicule() {
        return vehiculeReposietory.findAll();
    }

    @Override
    public List<Vehicule> rechercherParMarque(String marque) {
        return vehiculeReposietory.rechercherParMarque(marque);
    }

    @Override
    public List<Vehicule> rechercherParMarqueEtTarifInferieur(String marque, BigDecimal tarif) {
        return vehiculeReposietory.rechercherParMarqueEtTarif(marque, tarif);
    }

    @Override
    public List<Vehicule> rechercherParAgence(String nomAgence) {
        return vehiculeReposietory.rechercherVehiculesParAgence(nomAgence);
    }

    @Override
    public List<Vehicule> rechercherMarqueContenant(String mot) {
        return vehiculeReposietory.rechercherMarqueContenant(mot);
    }

    @Override
    public boolean existeParImmatriculation(String immatriculation) {
        return vehiculeReposietory.existeParImmatriculation(immatriculation);
    }

    @Override
    public List<Vehicule> tarifInferieur(BigDecimal tarif) {
        return vehiculeReposietory.vehiculesTarifInferieur(tarif);
    }

    @Override
    public List<Vehicule> triesParTarifDecroissant() {
        return vehiculeReposietory.vehiculesTriesTarifDecroissant();
    }

    @Override
    public List<Vehicule> marqueTarifSuperieur(String marque, BigDecimal tarif) {
        return vehiculeReposietory.vehiculesMarqueTarifSuperieur(marque, tarif);
    }

    @Override
    public List<Vehicule> marqueOuModele(String marque, String modele) {
        return vehiculeReposietory.vehiculesParMarqueOuModele(marque, modele);
    }

    @Override
    public List<Vehicule> disponiblesTriesParTarif() {
        return vehiculeReposietory.vehiculesParStatutTriesTarifCroissant(StatutVehicule.DISPONIBLE);
    }
}
