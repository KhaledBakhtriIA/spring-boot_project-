package tn.esprit.awelproj.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Table(name="Equipement")
@Entity
@Getter
@Setter
@NoArgsConstructor // constructeur non parametrer
@AllArgsConstructor // constructeur parametrer
public class Equipement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // genere par defaut et auto incrementer
    private Long idEquipement;
    @Column(nullable = false)
    private String libelle;

    @JsonIgnore
    @ManyToMany(mappedBy = "equipements")
    private List<Vehicule> vehicules;

}