package tn.esprit.awelproj.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.awelproj.models.Employe;
import tn.esprit.awelproj.repository.EmployeReposietory;

import java.util.List;

@Service
public class EmployeServiceImpl implements Employeservice {

    //injection du repository
    @Autowired
    private EmployeReposietory employeReposietory;

    @Override
    public Employe saveEmploye(Employe employe) {
        return employeReposietory.save(employe);
    }

    @Override
    public void deleteEmployeById(long idemploye) {
        employeReposietory.deleteById(idemploye);
    }

    @Override
    public Employe getEmployeById(long idemploye) {
        return employeReposietory.findById(idemploye).orElse(null);
    }

    @Override
    public List<Employe> getAllEmployes() {
        return employeReposietory.findAll();
    }
}
