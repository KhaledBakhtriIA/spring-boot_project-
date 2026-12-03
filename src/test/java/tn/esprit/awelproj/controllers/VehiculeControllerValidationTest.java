package tn.esprit.awelproj.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tn.esprit.awelproj.exception.ResourceNotFoundException;
import tn.esprit.awelproj.repository.VehiculeReposietory;
import tn.esprit.awelproj.service.Vehiculeservice;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(VehiculeController.class)
class VehiculeControllerValidationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private Vehiculeservice vehiculeservice;

    @MockitoBean
    private VehiculeReposietory vehiculeReposietory;

    @Test
    void postInvalideRenvoie400AvecMessagesFrancais() throws Exception {
        String corps = """
                {"immatriculation": "", "marque": "A", "tarifjournalier": -5}
                """;

        mockMvc.perform(post("/vehicule/ajoutervehicule")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(corps))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.immatriculation").value("L'immatriculation est obligatoire"))
                .andExpect(jsonPath("$.marque").value("La marque doit contenir entre 2 et 50 caractères"))
                .andExpect(jsonPath("$.tarifjournalier").value("Le tarif journalier doit être supérieur à 0"));

        verify(vehiculeservice, never()).creerVehicule(any());
    }

    @Test
    void postValideRenvoie201() throws Exception {
        String corps = """
                {"immatriculation": "123TU456", "marque": "Renault", "modele": "Clio",
                 "categorie": "CITADINE", "tarifjournalier": 45.50, "statut": "DISPONIBLE",
                 "agenceId": 1}
                """;

        mockMvc.perform(post("/vehicule/ajoutervehicule")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(corps))
                .andExpect(status().isCreated());

        verify(vehiculeservice).creerVehicule(any());
    }

    @Test
    void vehiculeInconnuRenvoie404() throws Exception {
        when(vehiculeservice.getVehiculeById(42L))
                .thenThrow(new ResourceNotFoundException("Véhicule introuvable : id=42"));

        mockMvc.perform(get("/vehicule/getById/42"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Véhicule introuvable : id=42"));
    }
}
