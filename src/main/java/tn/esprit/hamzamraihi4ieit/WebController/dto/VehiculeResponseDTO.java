package tn.esprit.hamzamraihi4ieit.WebController.dto;

import tn.esprit.hamzamraihi4ieit.domaine.StatutVehicule;
import tn.esprit.hamzamraihi4ieit.domaine.categorieVehicule;

import java.math.BigDecimal;
import java.util.List;

// DTO detaille : consultation d'un vehicule (GET vehicule/get/{id})
public record VehiculeResponseDTO(
        Long idVehicule,
        String immatriculation,
        String marque,
        String modele,
        categorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut,
        String nomAgence,
        List<String> libellesEquipements
) { }
