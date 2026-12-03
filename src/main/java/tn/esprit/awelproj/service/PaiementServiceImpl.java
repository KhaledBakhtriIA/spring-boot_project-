package tn.esprit.awelproj.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.awelproj.models.Paiement;
import tn.esprit.awelproj.repository.PaiementReposietory;

import java.util.List;

@Service
public class PaiementServiceImpl implements Paiementservice {

    //injection du repository
    @Autowired
    private PaiementReposietory paiementReposietory;

    @Override
    public Paiement savePaiement(Paiement paiement) {
        return paiementReposietory.save(paiement);
    }

    @Override
    public void deletePaiementById(long idpaiem) {
        paiementReposietory.deleteById(idpaiem);
    }

    @Override
    public Paiement getPaiementById(long idpaiem) {
        return paiementReposietory.findById(idpaiem).orElse(null);
    }

    @Override
    public List<Paiement> getallPaiement() {
        return paiementReposietory.findAll();
    }
}
