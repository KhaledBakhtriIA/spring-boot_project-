package tn.esprit.awelproj.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.awelproj.models.StatutReservation;

import java.time.LocalDate;

/**
 * DTO d'entrée pour la création d'une réservation.
 * Les relations sont transmises par identifiant.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDTO {

    @NotNull(message = "La date de début est obligatoire")
    @FutureOrPresent(message = "La date de début doit être aujourd'hui ou dans le futur")
    private LocalDate dateDebut;

    @NotNull(message = "La date de fin est obligatoire")
    private LocalDate dateFin;

    /** Optionnel : si absent, la réservation est créée EN_ATTENTE. */
    private StatutReservation statut;

    @NotNull(message = "Le client est obligatoire")
    private Long clientId;

    @NotNull(message = "Le véhicule est obligatoire")
    private Long vehiculeId;

    /** Optionnel : contrat associé. */
    private Long contratId;

    @AssertTrue(message = "La date de fin doit être postérieure à la date de début")
    public boolean isPeriodeValide() {
        return dateDebut == null || dateFin == null || dateFin.isAfter(dateDebut);
    }
}
