package tn.esprit.awelproj.service;

import org.springframework.stereotype.Service;
import tn.esprit.awelproj.models.Maintenance;

import java.util.List;



public interface Maintenanceservice {


    Maintenance saveMaintenance(Maintenance maintenance);
    void deleteMaintenanceById(long idmaintenance);
    Maintenance getMaintenanceById(long idmaintenance);
    List<Maintenance> getAllMaintenance();


}
