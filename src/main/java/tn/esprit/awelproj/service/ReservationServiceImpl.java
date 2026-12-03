package tn.esprit.awelproj.service;

import org.springframework.stereotype.Service;
import tn.esprit.awelproj.dto.ReservationDTO;
import tn.esprit.awelproj.exception.ResourceNotFoundException;
import tn.esprit.awelproj.models.Client;
import tn.esprit.awelproj.models.Contrat;
import tn.esprit.awelproj.models.Reservation;
import tn.esprit.awelproj.models.StatutReservation;
import tn.esprit.awelproj.models.Vehicule;
import tn.esprit.awelproj.repository.ClientReposietory;
import tn.esprit.awelproj.repository.ContratReposietory;
import tn.esprit.awelproj.repository.ReservationReposietory;
import tn.esprit.awelproj.repository.VehiculeReposietory;

import java.util.List;

@Service
public class ReservationServiceImpl implements Reservationservice {

    private final ReservationReposietory reservationReposietory;
    private final ClientReposietory clientReposietory;
    private final VehiculeReposietory vehiculeReposietory;
    private final ContratReposietory contratReposietory;

    public ReservationServiceImpl(ReservationReposietory reservationReposietory,
                                  ClientReposietory clientReposietory,
                                  VehiculeReposietory vehiculeReposietory,
                                  ContratReposietory contratReposietory) {
        this.reservationReposietory = reservationReposietory;
        this.clientReposietory = clientReposietory;
        this.vehiculeReposietory = vehiculeReposietory;
        this.contratReposietory = contratReposietory;
    }

    @Override
    public Reservation creerReservation(ReservationDTO dto) {
        Client client = clientReposietory.findById(dto.getClientId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Client introuvable : id=" + dto.getClientId()));
        Vehicule vehicule = vehiculeReposietory.findById(dto.getVehiculeId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Véhicule introuvable : id=" + dto.getVehiculeId()));

        Reservation reservation = new Reservation();
        reservation.setDateDebut(dto.getDateDebut());
        reservation.setDateFin(dto.getDateFin());
        reservation.setStatut(dto.getStatut() != null ? dto.getStatut() : StatutReservation.EN_ATTENTE);
        reservation.setClient(client);
        reservation.setVehicule(vehicule);

        if (dto.getContratId() != null) {
            Contrat contrat = contratReposietory.findById(dto.getContratId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Contrat introuvable : id=" + dto.getContratId()));
            reservation.setContrat(contrat);
        }
        return reservationReposietory.save(reservation);
    }

    @Override
    public void deleteReservationById(long idreservation) {
        reservationReposietory.deleteById(idreservation);
    }

    @Override
    public Reservation getReservationById(long idreservation) {
        return reservationReposietory.findById(idreservation)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Réservation introuvable : id=" + idreservation));
    }

    @Override
    public List<Reservation> getAllReservation() {
        return reservationReposietory.findAll();
    }
}
