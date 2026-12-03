package tn.esprit.awelproj.service;

import tn.esprit.awelproj.dto.ReservationDTO;
import tn.esprit.awelproj.models.Reservation;

import java.util.List;

public interface Reservationservice {


    Reservation creerReservation(ReservationDTO dto);
    void deleteReservationById(long idreservation);
     Reservation getReservationById(long idreservation);
     List<Reservation> getAllReservation();

}
