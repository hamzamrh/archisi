package tn.esprit.hamzamraihi4ieit.Service.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.hamzamraihi4ieit.Repository.IAgenceRepository;
import tn.esprit.hamzamraihi4ieit.Repository.IEquipementsRepository;
import tn.esprit.hamzamraihi4ieit.Repository.IVehiculeRepository;
import tn.esprit.hamzamraihi4ieit.Service.IVehiculeServices;
import tn.esprit.hamzamraihi4ieit.WebController.dto.NbVehiculesAgenceDTO;
import tn.esprit.hamzamraihi4ieit.WebController.dto.VehiculeMapper;
import tn.esprit.hamzamraihi4ieit.WebController.dto.VehiculeRequestDTO;
import tn.esprit.hamzamraihi4ieit.WebController.dto.VehiculeResponseDTO;
import tn.esprit.hamzamraihi4ieit.WebController.dto.VehiculeResumeDTO;
import tn.esprit.hamzamraihi4ieit.WebController.exception.BusinessException;
import tn.esprit.hamzamraihi4ieit.WebController.exception.ResourceNotFoundException;
import tn.esprit.hamzamraihi4ieit.domaine.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeServices {

    private final IVehiculeRepository iVehiculeRepository;
    private final IAgenceRepository iAgenceRepository;
    private final IEquipementsRepository iEquipementsRepository;
    private final VehiculeMapper vehiculeMapper;


    // ===================== TP DTO : consultation, liste et creation =====================

    @Override
    @Transactional(readOnly = true)
    public VehiculeResponseDTO findById(Long id) {
        // version 1 : iVehiculeRepository.findById(id) -> 3 requetes (vehicule, puis agence et equipements en LAZY)
        // version J7 : une seule requete avec JOIN FETCH sur l'agence et les equipements
        vehicule vehicule = iVehiculeRepository.findByIdAvecEquipements(id)
                .orElseThrow(() -> new ResourceNotFoundException("vehicule " + id + " not found"));
        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findAll() {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findAll());
    }

    @Override
    @Transactional
    public VehiculeResponseDTO create(VehiculeRequestDTO dto) {
        // K6 : une immatriculation deja utilisee leve une exception metier
        if (iVehiculeRepository.existsByImmatriculation(dto.immatriculation())) {
            throw new BusinessException("immatriculation " + dto.immatriculation() + " deja utilisee");
        }
        // 1 : conversion DTO -> entite (statut DISPONIBLE, agence et collections ignorees)
        vehicule vehicule = vehiculeMapper.toEntity(dto);
        // 2 : l'agence est resolue par le service puis associee (methode de synchronisation)
        Agence agence = iAgenceRepository.findById(dto.agenceId())
                .orElseThrow(() -> new ResourceNotFoundException("agence " + dto.agenceId() + " not found"));
        agence.addVehicule(vehicule);
        // 3 : enregistrement puis DTO de reponse
        return vehiculeMapper.toDto(iVehiculeRepository.save(vehicule));
    }

    @Override
    public vehicule update(vehicule vehicule) {
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteById(Long id) {
        iVehiculeRepository.deleteById(id);

    }

    @Override
    public vehicule assignToAgence(long idVehicule, long idagence) {
        vehicule vehicule = iVehiculeRepository.findById(idVehicule).orElseThrow(() -> new EntityNotFoundException("vehicule not found"));
        Agence agence = iAgenceRepository.findById(idagence).orElseThrow(() -> new EntityNotFoundException("agence not found"));
        vehicule.setAgence(agence);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public vehicule assignTo(long idVehicule, long iddoc) {
        return null;
    }


    @Override
    public vehicule assignToEquipement(long idVehicule, long idEquipement) {
        vehicule vehicule = iVehiculeRepository.findById(idVehicule).orElseThrow(() -> new EntityNotFoundException("vehicule not found"));
        Equipements equipement = iEquipementsRepository.findById(idEquipement).orElseThrow(() -> new EntityNotFoundException("Équipement not found"));
        vehicule.getEquipements().add(equipement);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public vehicule unassignToAgence(long idVehicule, long idagence) {
        vehicule vehicule = iVehiculeRepository.findById(idVehicule).orElseThrow(() -> new EntityNotFoundException("vehicule not found"));
        Agence agence = iAgenceRepository.findById(idagence).orElseThrow(() -> new EntityNotFoundException("agence not found"));
        vehicule.setAgence(null);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public vehicule unassignToEquipement(long idVehicule, long idEquipement) {
        vehicule vehicule = iVehiculeRepository.findById(idVehicule).orElseThrow(() -> new EntityNotFoundException("vehicule not found"));
        Equipements equipement = iEquipementsRepository.findById(idEquipement).orElseThrow(() -> new EntityNotFoundException("Équipement not found"));
        vehicule.getEquipements().remove(equipement);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public vehicule addVehiculeAndAssignToAgence(vehicule vehicule, long idagence) {
        Agence agence = iAgenceRepository.findById(idagence).orElseThrow(() -> new EntityNotFoundException("agence not found"));
        //affectation agence a vehicule
        vehicule.setAgence(agence);
        //save : ajoute le vehicule + ses equipements grace au cascade PERSIST
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public List<vehicule> getAllBycategorie(categorieVehicule categorie) {
        return iVehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<vehicule> getAllBycategorieandTarifJournalierBetween(categorieVehicule categorie, BigDecimal min, BigDecimal max) {
        return iVehiculeRepository.findByCategorieAndTarifJournalierBetween(categorie, min, max);
    }


    // ===================== Keywords (K1 a K10) =====================

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByMarque(String marque) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByMarque(marque));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByCategorieAndStatut(categorieVehicule categorie, StatutVehicule statut) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByCategorieAndStatut(categorie, statut));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByTarifBetween(BigDecimal min, BigDecimal max) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByTarifJournalierBetweenOrderByTarifJournalierAsc(min, max));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByModeleContenant(String motCle) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByModeleContainingIgnoreCase(motCle));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByCategories(List<categorieVehicule> categories) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByCategorieIn(categories));
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByImmatriculation(String immatriculation) {
        return iVehiculeRepository.existsByImmatriculation(immatriculation);
    }

    @Override
    @Transactional(readOnly = true)
    public long countByStatut(StatutVehicule statut) {
        return iVehiculeRepository.countByStatut(statut);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findTop3MoinsChers() {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findTop3ByOrderByTarifJournalierAsc());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByAgence(Long agenceId) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByAgenceIdAgence(agenceId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findSansAgence() {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByAgenceIsNull());
    }


    // ===================== Jointures JPQL (J1 a J8) =====================

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByVilleAgence(String ville) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByVilleAgence(ville));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByEquipement(String libelle) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByEquipement(libelle));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findAvecAuMoinsNEquipements(n));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findReservesParClient(Long clientId) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findReservesParClient(clientId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findJamaisReserves() {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findJamaisReserves());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findEnMaintenanceLe(date));
    }

    @Override
    @Transactional(readOnly = true)
    public List<NbVehiculesAgenceDTO> compterParAgence() {
        return iVehiculeRepository.compterParAgence();
    }
}
