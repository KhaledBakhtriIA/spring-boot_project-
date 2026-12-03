package tn.esprit.awelproj.service;

import tn.esprit.awelproj.models.Contrat;

import java.util.List;

public interface Contratservice {

   Contrat saveContrat(Contrat contrat);
   void deleteContratById(long idcontrat);
   Contrat getContratById(long idcontrat);
   List<Contrat> getallContrat();


}
