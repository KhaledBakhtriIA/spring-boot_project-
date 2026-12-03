package tn.esprit.awelproj.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.awelproj.models.Contrat;


@Repository

public interface ContratReposietory extends JpaRepository<Contrat, Long> {

}
