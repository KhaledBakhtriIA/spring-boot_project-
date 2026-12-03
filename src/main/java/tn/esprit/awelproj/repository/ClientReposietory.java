package tn.esprit.awelproj.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.awelproj.models.Client;

@Repository

public interface ClientReposietory extends JpaRepository<Client, Long> {

}
