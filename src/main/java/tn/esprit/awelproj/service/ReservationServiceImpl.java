package tn.esprit.awelproj.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.awelproj.models.Reservation;
import tn.esprit.awelproj.repository.ReservationReposietory;

import java.util.List;

@Service
public class ReservationServiceImpl implements Reservationservice {

    //injection du repository
    @Autowired
    private ReservationReposietory reservationReposietory;

    @Override
    public Reservation saveReservation(Reservation reservation) {
        return reservationReposietory.save(reservation);
    }

    @Override
    public void deleteReservationById(long idreservation) {
        reservationReposietory.deleteById(idreservation);
    }

    @Override
    public Reservation getReservationById(long idreservation) {
        return reservationReposietory.findById(idreservation).orElse(null);
    }

    @Override
    public List<Reservation> getAllReservation() {
        return reservationReposietory.findAll();
    }
}
