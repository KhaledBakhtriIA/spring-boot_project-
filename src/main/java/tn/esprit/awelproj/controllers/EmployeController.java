package tn.esprit.awelproj.controllers;

import org.springframework.web.bind.annotation.*;
import tn.esprit.awelproj.models.Employe;
import tn.esprit.awelproj.service.Employeservice;

import java.util.List;

@RestController
@RequestMapping("/employe")
public class EmployeController {
    private final Employeservice employeservice;

    public EmployeController(Employeservice employeservice) {
        this.employeservice = employeservice;
    }
    @PostMapping("/ajouteremploye")
    public void ajouterEmploye(@RequestBody Employe employe) {
        employeservice.saveEmploye(employe);
    }
    @DeleteMapping("/deleteemploye/{id}")
    public void deleteEmploye(@PathVariable Long id) {
        employeservice.deleteEmployeById(id);
    }
    @GetMapping("/getById/{id}")
    public Employe getEmployeById(@PathVariable("id") long id) {
        return employeservice.getEmployeById(id);
    }
    @GetMapping
    public List<Employe> getAllEmployes() {
        return employeservice.getAllEmployes();
    }
}
