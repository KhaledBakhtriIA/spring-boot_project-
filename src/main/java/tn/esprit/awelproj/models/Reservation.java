package tn.esprit.awelproj.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Table(name="Reservation")
@Entity
@Getter
@Setter
@NoArgsConstructor // constructeur non parametrer
@AllArgsConstructor // constructeur parametrer
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // genere par defaut et auto incrementer
    private long idReservation;
    @Column(nullable = false)
    private LocalDate dateDebut;
    @Column(nullable = false)
    private LocalDate dateFin;
    @Enumerated(EnumType.STRING)
    private StatutReservation statut;

    @ManyToOne
    private Client client;

    @ManyToOne
    private Vehicule vehicule;

    @OneToOne
    private Contrat contrat;
}