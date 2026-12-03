package tn.esprit.awelproj.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Table(name="Vehiculle")

@Entity
@Getter
@Setter
@NoArgsConstructor // constructeur non parametrer
@AllArgsConstructor // constricteure parmeter


public class Vehicule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //generet par defaut et auto incrumenter
    private   Long idVehicule;
    @Column(name="immatricul",nullable = false)
    private   String immatriculation;
    private   String marque;
    private   String modele;
    @Enumerated(EnumType.STRING)
    //ordinole stoker 1.0.3
    private   CategorieVehicule categorie;
    private BigDecimal tarifjournalier;

    @Enumerated(EnumType.STRING)
    private   StatutVehicule statut;

    @ManyToOne
    private Agence agence;

    @ManyToMany
    private List<Equipement> equipements;

    @JsonIgnore
    @OneToMany(mappedBy = "vehicule")
    private List<Reservation> reservations;
}
