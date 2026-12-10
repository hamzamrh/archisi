package tn.esprit.hamzamraihi4iet_i4.Services;

import tn.esprit.hamzamraihi4iet_i4.Domaine.StatutVehicule;
import tn.esprit.hamzamraihi4iet_i4.Domaine.Vehicule;
import tn.esprit.hamzamraihi4iet_i4.Domaine.categorieVehicule;
import tn.esprit.hamzamraihi4iet_i4.WebController.dto.NbVehiculesAgenceDTO;
import tn.esprit.hamzamraihi4iet_i4.WebController.dto.VehiculeRequestDTO;
import tn.esprit.hamzamraihi4iet_i4.WebController.dto.VehiculeResponseDTO;
import tn.esprit.hamzamraihi4iet_i4.WebController.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IVehiculeService {

    VehiculeResponseDTO create(VehiculeRequestDTO dto);

    VehiculeResponseDTO findById(Long id);

    List<VehiculeResumeDTO> findAll();

    Vehicule update(Long id, Vehicule vehicule);

    void deleteById(Long id);

    Vehicule assignToAgence(Long idVehicule, Long idAgence);

    Vehicule assignToEquipement(Long idVehicule, Long idEquipement);

    Vehicule UnassignToAgence(Long idVehicule, Long idAgence);

    Vehicule UnassignToEquipement(Long idVehicule, Long idEquipement);

    Vehicule addVehiculeAndAssignToAgence(Vehicule vehicule, Long idAgence);

    List<Vehicule> getAllBycategorie(categorieVehicule categorie);

    List<Vehicule> getAllByCatAndTarif(categorieVehicule categorie, BigDecimal min, BigDecimal max);

    List<VehiculeResumeDTO> afficherVehiculesReserves(String email);

    List<VehiculeResumeDTO> findByMarque(String marque);

    List<VehiculeResumeDTO> findByCategorieAndStatut(categorieVehicule categorie, StatutVehicule statut);

    List<VehiculeResumeDTO> findByTarifEntre(BigDecimal min, BigDecimal max);

    List<VehiculeResumeDTO> findByModeleContenant(String motCle);

    List<VehiculeResumeDTO> findByCategories(List<categorieVehicule> categories);

    boolean existeImmatriculation(String immatriculation);

    long compterParStatut(StatutVehicule statut);

    List<VehiculeResumeDTO> findTop3MoinsChers();

    List<VehiculeResumeDTO> findByAgence(Long agenceId);

    List<VehiculeResumeDTO> findSansAgence();

    List<VehiculeResumeDTO> findByVilleAgence(String ville);

    List<VehiculeResumeDTO> findByEquipement(String libelle);

    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n);

    List<VehiculeResumeDTO> findReservesParClient(Long clientId);

    List<VehiculeResumeDTO> findJamaisReserves();

    List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date);

    List<NbVehiculesAgenceDTO> compterParAgence();

    void alert();
}