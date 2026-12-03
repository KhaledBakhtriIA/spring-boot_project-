package tn.esprit.awelproj.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.awelproj.models.Contrat;
import tn.esprit.awelproj.repository.ContratReposietory;

import java.util.List;

@Service
public class ContratServiceImpl implements Contratservice {

    //injection du repository
    @Autowired
    private ContratReposietory contratReposietory;

    @Override
    public Contrat saveContrat(Contrat contrat) {
        return contratReposietory.save(contrat);
    }

    @Override
    public void deleteContratById(long idcontrat) {
        contratReposietory.deleteById(idcontrat);
    }

    @Override
    public Contrat getContratById(long idcontrat) {
        return contratReposietory.findById(idcontrat).orElse(null);
    }

    @Override
    public List<Contrat> getallContrat() {
        return contratReposietory.findAll();
    }
}
