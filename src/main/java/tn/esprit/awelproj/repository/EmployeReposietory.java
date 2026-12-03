package tn.esprit.awelproj.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.awelproj.models.Employe;

@Repository

public interface EmployeReposietory extends JpaRepository<Employe, Long> {

}
