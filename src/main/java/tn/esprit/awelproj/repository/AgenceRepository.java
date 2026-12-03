package tn.esprit.awelproj.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.awelproj.models.Agence;
import org.springframework.stereotype.Repository;
@Repository

public interface AgenceRepository extends JpaRepository<Agence,Long> {
}
