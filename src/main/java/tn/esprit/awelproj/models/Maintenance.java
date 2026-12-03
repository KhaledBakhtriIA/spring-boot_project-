package tn.esprit.awelproj.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Table(name="Maintenance")
@Entity
@Getter
@Setter
@NoArgsConstructor // constructeur non parametrer
@AllArgsConstructor // constructeur parametrer
public class Maintenance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // genere par defaut et auto incrementer
    private long idMaintenance;
    @Column(nullable = false)
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String description;

    @ManyToOne
    private Vehicule vehicule;

}