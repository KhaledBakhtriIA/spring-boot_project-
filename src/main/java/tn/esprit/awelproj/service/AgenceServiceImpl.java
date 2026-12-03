package tn.esprit.awelproj.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.awelproj.models.Agence;
import tn.esprit.awelproj.repository.AgenceRepository;

import java.util.List;

@Service
public class AgenceServiceImpl implements Agenceservice{

    @Autowired
    private AgenceRepository agenceRepository;

    @Override
    public Agence saveAgence(Agence Agence) {
        return  agenceRepository.save(Agence);
    }

    @Override
    public void deleteAgence(long idAgence) {
        agenceRepository.deleteById(idAgence);
    }

    @Override
    public Agence getAgenceById(long idAgence) {
        return agenceRepository.findById(idAgence).get();
    }

    @Override
    public List<Agence> getallAgence() {
        return agenceRepository.findAll();
    }
    //injextion des service


}
