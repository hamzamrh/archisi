package tn.esprit.hamzamraihi4iet_i4.WebController.dto;

import tn.esprit.hamzamraihi4iet_i4.Domaine.StatutVehicule;
import tn.esprit.hamzamraihi4iet_i4.Domaine.categorieVehicule;

import java.math.BigDecimal;
import java.util.List;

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