package tn.esprit.awelproj.service;

import tn.esprit.awelproj.models.Agence;
import tn.esprit.awelproj.models.Agence;

import java.util.List;

public interface Agenceservice {

    Agence saveAgence(Agence Agence);
    void deleteAgence(long idAgence);
    Agence getAgenceById(long idAgence);

    List<Agence> getallAgence();




}
