package tn.esprit.awelproj.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Table(name="Agence")
@Entity
@Getter
@Setter
@NoArgsConstructor // constructeur non parametrer
@AllArgsConstructor // constructeur parametrer
public class Agence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // genere par defaut et auto incrementer
    private Long idAgence;
    @Column(nullable = false)
    private String nom;
    private String ville;
    private String adresse;
    private String telephone;


    @JsonIgnore
    @OneToMany(mappedBy = "agence")
    private List<Vehicule> vehicules;

    @JsonIgnore
    @OneToMany(mappedBy = "agence")
    private List<Employe> employes;
}