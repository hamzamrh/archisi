package tn.esprit.hamzamraihi4ieit.Service;

import tn.esprit.hamzamraihi4ieit.WebController.dto.NbVehiculesAgenceDTO;
import tn.esprit.hamzamraihi4ieit.WebController.dto.VehiculeRequestDTO;
import tn.esprit.hamzamraihi4ieit.WebController.dto.VehiculeResponseDTO;
import tn.esprit.hamzamraihi4ieit.WebController.dto.VehiculeResumeDTO;
import tn.esprit.hamzamraihi4ieit.domaine.StatutVehicule;
import tn.esprit.hamzamraihi4ieit.domaine.categorieVehicule;
import tn.esprit.hamzamraihi4ieit.domaine.vehicule;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IVehiculeServices {
    // ===== TP DTO : consultation, liste et creation =====
    VehiculeResponseDTO findById(Long id);
    List<VehiculeResumeDTO> findAll();
    VehiculeResponseDTO create(VehiculeRequestDTO dto);

    vehicule update(vehicule vehicule);
    void deleteById(Long id);
    vehicule assignToAgence(long idVehicule, long idagence);
    vehicule assignTo(long idVehicule, long iddoc);
    vehicule assignToEquipement(long idVehicule, long idEquipement);
    vehicule unassignToAgence(long idVehicule, long idagence);
    vehicule unassignToEquipement(long idVehicule, long idEquipement);
    vehicule addVehiculeAndAssignToAgence(vehicule vehicule, long idagence);
    List<vehicule> getAllBycategorie(categorieVehicule categorie);
    List<vehicule> getAllBycategorieandTarifJournalierBetween(categorieVehicule categorie,BigDecimal min, BigDecimal max);

    // ===== Keywords (K1 a K10) =====
    List<VehiculeResumeDTO> findByMarque(String marque);
    List<VehiculeResumeDTO> findByCategorieAndStatut(categorieVehicule categorie, StatutVehicule statut);
    List<VehiculeResumeDTO> findByTarifBetween(BigDecimal min, BigDecimal max);
    List<VehiculeResumeDTO> findByModeleContenant(String motCle);
    List<VehiculeResumeDTO> findByCategories(List<categorieVehicule> categories);
    boolean existsByImmatriculation(String immatriculation);
    long countByStatut(StatutVehicule statut);
    List<VehiculeResumeDTO> findTop3MoinsChers();
    List<VehiculeResumeDTO> findByAgence(Long agenceId);
    List<VehiculeResumeDTO> findSansAgence();

    // ===== Jointures JPQL (J1 a J8) =====
    List<VehiculeResumeDTO> findByVilleAgence(String ville);
    List<VehiculeResumeDTO> findByEquipement(String libelle);
    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n);
    List<VehiculeResumeDTO> findReservesParClient(Long clientId);
    List<VehiculeResumeDTO> findJamaisReserves();
    List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date);
    // J7 : utilise directement dans findById
    List<NbVehiculesAgenceDTO> compterParAgence();
}
