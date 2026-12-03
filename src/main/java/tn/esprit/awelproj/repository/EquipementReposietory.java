package tn.esprit.awelproj.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.awelproj.models.Equipement;

@Repository

public interface EquipementReposietory extends JpaRepository<Equipement, Long> {

}
