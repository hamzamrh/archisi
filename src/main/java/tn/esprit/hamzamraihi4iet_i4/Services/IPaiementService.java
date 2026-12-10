package tn.esprit.hamzamraihi4iet_i4.Services;

import tn.esprit.hamzamraihi4iet_i4.Domaine.Paiement;

import java.util.List;

public interface IPaiementService {

    Paiement findById(Long id);

    List<Paiement> findAll();
}
