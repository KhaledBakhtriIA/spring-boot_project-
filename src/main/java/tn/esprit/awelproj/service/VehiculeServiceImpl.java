package tn.esprit.awelproj.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.awelproj.models.Vehicule;
import tn.esprit.awelproj.repository.VehiculeReposietory;

import java.util.List;

@Service
public class VehiculeServiceImpl implements Vehiculeservice{

    @Autowired
    private VehiculeReposietory vehiculeReposietory;
    //injextion des service

    @Override
    public Vehicule saveVehicule(Vehicule vehicule) {
        return vehiculeReposietory.save(vehicule);
    }

    @Override
    public void deleteVehicule(long vehicule) {
        vehiculeReposietory.deleteById(vehicule);
    }

    @Override
    public Vehicule getVehiculeById(long idVehicule) {
        return vehiculeReposietory.findById(idVehicule).get();
    }

    @Override
    public List<Vehicule> getallVehicule() {
        return vehiculeReposietory.findAll();

    }
}
