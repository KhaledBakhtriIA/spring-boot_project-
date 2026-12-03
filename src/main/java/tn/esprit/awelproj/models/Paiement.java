package tn.esprit.awelproj.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Table(name="Paiement")
@Entity
@Getter
@Setter
@NoArgsConstructor // constructeur non parametrer
@AllArgsConstructor // constructeur parametrer
public class Paiement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // genere par defaut et auto incrementer
    private long idPaiement;
    @Column(nullable = false)
    private BigDecimal montant;
    private LocalDate datePaiement;
    @Enumerated(EnumType.STRING)
    private ModePaiement modePaiement;



    @ManyToOne
    private Contrat contrat;
}