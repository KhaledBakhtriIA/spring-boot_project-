package tn.esprit.awelproj.service;

import tn.esprit.awelproj.models.Paiement;

import java.util.List;

public interface Paiementservice {

    Paiement savePaiement(Paiement paiem);
    void deletePaiementById(long idpaiem);
    Paiement getPaiementById(long idpaiem);
    List<Paiement> getallPaiement();


}
