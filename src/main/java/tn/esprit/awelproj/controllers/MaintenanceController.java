package tn.esprit.awelproj.controllers;

import org.springframework.web.bind.annotation.*;
import tn.esprit.awelproj.models.Maintenance;
import tn.esprit.awelproj.service.Maintenanceservice;

import java.util.List;

@RestController
@RequestMapping("/maintenance")
public class MaintenanceController {
    private final Maintenanceservice maintenanceservice;

    public MaintenanceController(Maintenanceservice maintenanceservice) {
        this.maintenanceservice = maintenanceservice;
    }
    @PostMapping("/ajoutermaintenance")
    public void ajouterMaintenance(@RequestBody Maintenance maintenance) {
        maintenanceservice.saveMaintenance(maintenance);
    }
    @DeleteMapping("/deletemaintenance/{id}")
    public void deleteMaintenance(@PathVariable Long id) {
        maintenanceservice.deleteMaintenanceById(id);
    }
    @GetMapping("/getById/{id}")
    public Maintenance getMaintenanceById(@PathVariable("id") long id) {
        return maintenanceservice.getMaintenanceById(id);
    }
    @GetMapping
    public List<Maintenance> getAllMaintenances() {
        return maintenanceservice.getAllMaintenance();
    }
}
