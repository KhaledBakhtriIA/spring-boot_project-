package tn.esprit.awelproj.controllers;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.awelproj.dto.ReservationDTO;
import tn.esprit.awelproj.models.Reservation;
import tn.esprit.awelproj.service.Reservationservice;

import java.util.List;

@RestController
@RequestMapping("/reservation")
public class ReservationController {
    private final Reservationservice reservationservice;

    public ReservationController(Reservationservice reservationservice) {
        this.reservationservice = reservationservice;
    }
    @PostMapping("/ajouterreservation")
    public ResponseEntity<Reservation> ajouterReservation(@Valid @RequestBody ReservationDTO dto) {
        Reservation creee = reservationservice.creerReservation(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creee);
    }
    @DeleteMapping("/deletereservation/{id}")
    public void deleteReservation(@PathVariable Long id) {
        reservationservice.deleteReservationById(id);
    }
    @GetMapping("/getById/{id}")
    public Reservation getReservationById(@PathVariable("id") long id) {
        return reservationservice.getReservationById(id);
    }
    @GetMapping
    public List<Reservation> getAllReservations() {
        return reservationservice.getAllReservation();
    }
}
