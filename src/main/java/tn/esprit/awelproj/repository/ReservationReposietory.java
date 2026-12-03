package tn.esprit.awelproj.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.awelproj.models.Reservation;

@Repository

public interface ReservationReposietory extends JpaRepository<Reservation, Long> {

}
