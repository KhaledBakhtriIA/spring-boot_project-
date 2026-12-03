package tn.esprit.awelproj.service;

import tn.esprit.awelproj.models.Employe;

import java.util.List;

public interface Employeservice {

    Employe saveEmploye(Employe employe);
    void deleteEmployeById(long idemploye);
    Employe getEmployeById(long idemploye);
    List<Employe> getAllEmployes();


}
