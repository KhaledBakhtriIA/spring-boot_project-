package tn.esprit.awelproj.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.awelproj.models.StatutVehicule;
import tn.esprit.awelproj.models.Vehicule;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.List;
@Repository

public interface VehiculeReposietory extends JpaRepository<Vehicule, Long> {
    @Query("SELECT v FROM Vehicule v WHERE v.marque = :marque")
    List<Vehicule> rechercherParMarque(@Param("marque") String marque);

    @Query("SELECT v FROM Vehicule v WHERE v.marque = :marque AND" +
            " v.tarifjournalier < :tarif")
    List<Vehicule> rechercherParMarqueEtTarif(
            @Param("marque") String marque,
            @Param("tarif") BigDecimal tarif);
    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE a.nom = :nom")
    List<Vehicule> rechercherVehiculesParAgence(@Param("nom") String nom);

    // 1. marque contient un mot
    @Query("SELECT v FROM Vehicule v WHERE LOWER(v.marque) LIKE LOWER(CONCAT('%', :mot, '%'))")
    List<Vehicule> rechercherMarqueContenant(@Param("mot") String mot);

    // 2. existe avec une immatriculation donnée
    @Query("SELECT COUNT(v) > 0 FROM Vehicule v WHERE v.immatriculation = :immatriculation")
    boolean existeParImmatriculation(@Param("immatriculation") String immatriculation);

    // 3. tarif inférieur à une valeur
    @Query("SELECT v FROM Vehicule v WHERE v.tarifjournalier < :tarif")
    List<Vehicule> vehiculesTarifInferieur(@Param("tarif") BigDecimal tarif);

    // 4. triés par tarif décroissant
    @Query("SELECT v FROM Vehicule v ORDER BY v.tarifjournalier DESC")
    List<Vehicule> vehiculesTriesTarifDecroissant();

    // 5. d'une marque dont le tarif dépasse une valeur
    @Query("SELECT v FROM Vehicule v WHERE v.marque = :marque AND v.tarifjournalier > :tarif")
    List<Vehicule> vehiculesMarqueTarifSuperieur(@Param("marque") String marque,
                                                 @Param("tarif") BigDecimal tarif);

    // 6. d'une marque OU d'un modèle
    @Query("SELECT v FROM Vehicule v WHERE v.marque = :marque OR v.modele = :modele")
    List<Vehicule> vehiculesParMarqueOuModele(@Param("marque") String marque,
                                              @Param("modele") String modele);

    // 7. disponibles triés par tarif croissant
    @Query("SELECT v FROM Vehicule v WHERE v.statut = :statut ORDER BY v.tarifjournalier ASC")
    List<Vehicule> vehiculesParStatutTriesTarifCroissant(@Param("statut") StatutVehicule statut);
}

