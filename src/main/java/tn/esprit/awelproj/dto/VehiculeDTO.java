package tn.esprit.awelproj.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.awelproj.models.CategorieVehicule;
import tn.esprit.awelproj.models.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

/**
 * DTO d'entrée pour la création d'un véhicule.
 * Les contraintes sont portées par le DTO, pas par l'entité.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehiculeDTO {

    @NotBlank(message = "L'immatriculation est obligatoire")
    @Size(max = 20, message = "L'immatriculation ne doit pas dépasser 20 caractères")
    private String immatriculation;

    @NotBlank(message = "La marque est obligatoire")
    @Size(min = 2, max = 50, message = "La marque doit contenir entre 2 et 50 caractères")
    private String marque;

    @NotBlank(message = "Le modèle est obligatoire")
    @Size(max = 50, message = "Le modèle ne doit pas dépasser 50 caractères")
    private String modele;

    @NotNull(message = "La catégorie est obligatoire")
    private CategorieVehicule categorie;

    @NotNull(message = "Le tarif journalier est obligatoire")
    @DecimalMin(value = "0.01", message = "Le tarif journalier doit être supérieur à 0")
    private BigDecimal tarifjournalier;

    @NotNull(message = "Le statut est obligatoire")
    private StatutVehicule statut;

    @NotNull(message = "L'agence est obligatoire")
    private Long agenceId;

    /** Identifiants des équipements à associer (optionnel). */
    private List<Long> equipementIds;
}
