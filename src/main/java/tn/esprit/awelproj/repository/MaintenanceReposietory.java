package tn.esprit.awelproj.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.awelproj.models.Maintenance;

@Repository

public interface MaintenanceReposietory extends JpaRepository<Maintenance, Long> {

}
