package tn.esprit.awelproj.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.awelproj.models.Equipement;
import tn.esprit.awelproj.repository.EquipementReposietory;

import java.util.List;

@Service
public class EquipementServiceImpl implements Equipementservice {

    //injection du repository
    @Autowired
    private EquipementReposietory equipementReposietory;

    @Override
    public Equipement saveEquipement(Equipement equipement) {
        return equipementReposietory.save(equipement);
    }

    @Override
    public void deleteEquipementById(long idequipement) {
        equipementReposietory.deleteById(idequipement);
    }

    @Override
    public Equipement getEquipementById(long idequipement) {
        return equipementReposietory.findById(idequipement).orElse(null);
    }

    @Override
    public List<Equipement> getAllEquipement() {
        return equipementReposietory.findAll();
    }
}
