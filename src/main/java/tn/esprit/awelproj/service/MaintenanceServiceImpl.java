package tn.esprit.awelproj.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.awelproj.models.Maintenance;
import tn.esprit.awelproj.repository.MaintenanceReposietory;

import java.util.List;

@Service
public class MaintenanceServiceImpl implements Maintenanceservice {

    //injection du repository
    @Autowired
    private MaintenanceReposietory maintenanceReposietory;

    @Override
    public Maintenance saveMaintenance(Maintenance maintenance) {
        return maintenanceReposietory.save(maintenance);
    }

    @Override
    public void deleteMaintenanceById(long idmaintenance) {
        maintenanceReposietory.deleteById(idmaintenance);
    }

    @Override
    public Maintenance getMaintenanceById(long idmaintenance) {
        return maintenanceReposietory.findById(idmaintenance).orElse(null);
    }

    @Override
    public List<Maintenance> getAllMaintenance() {
        return maintenanceReposietory.findAll();
    }
}
