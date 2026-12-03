package tn.esprit.awelproj.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Table(name="Client")
@Entity
@Getter
@Setter
@NoArgsConstructor // constructeur non parametrer
@AllArgsConstructor // constructeur parametrer
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // genere par defaut et auto incrementer
    private long idClient;
    @Column(nullable = false)
    private String nom;
    @Column(nullable = false)
    private String prenom;
    @Column(nullable = false, unique = true)
    private String email;
    private String telephone;
    @Column(nullable = false, unique = true)
    private String numPermis;
    private LocalDate dateInscription;
    @OneToMany(mappedBy = "client")
    private List<Reservation> reservations;
}