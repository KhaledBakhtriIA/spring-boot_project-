package tn.esprit.awelproj.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.awelproj.models.Paiement;

@Repository

public interface PaiementReposietory extends JpaRepository<Paiement, Long> {

}
