package tn.esprit.hamzamraihi4ieit.WebController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.hamzamraihi4ieit.Service.IVehiculeServices;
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

@Tag(name = "Vehicule", description = "Gestion de la flotte de vehicules")
@RestController
@RequestMapping("vehicule")
@RequiredArgsConstructor
public class VehiculeRestController {

    private final IVehiculeServices vehiculeServices;
    private final IVehiculeServices iVehiculeServices;

    // ===================== TP DTO : creation, liste et consultation =====================

    @Operation(summary = "Ajouter un vehicule (VehiculeRequestDTO valide -> 201)")
    @PostMapping("add")
    public ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeServices.create(dto));
    }

    @Operation(summary = "Lister les vehicules (format resume)")
    @GetMapping("all")
    public List<VehiculeResumeDTO> getAll() {
        return vehiculeServices.findAll();
    }

    @Operation(summary = "Afficher un vehicule par son id (J7 : agence + equipements en une requete)")
    @GetMapping("get/{id}")
    public VehiculeResponseDTO getById(@PathVariable Long id) {
        return vehiculeServices.findById(id);
    }

    @Operation(summary = "Modifier un vehicule")
    @PutMapping("update")
    public vehicule update(@RequestBody vehicule vehicule) {
        return vehiculeServices.update(vehicule);
    }

    @Operation(summary = "Supprimer un vehicule par son id")
    @DeleteMapping("delete/{id}")
    public void delete(@PathVariable Long id) {
        vehiculeServices.deleteById(id);
    }

    @PutMapping("/{idVehicule}/{idAgence}")
    vehicule assignToAgence(@PathVariable long idVehicule, @PathVariable long idAgence) {
        return iVehiculeServices.assignToAgence(idVehicule, idAgence);
    }

    @PutMapping("/assignToEquipement/{idVehicule}/{idEquipement}")
    vehicule assignToEquipement(@PathVariable long idVehicule, @PathVariable long idEquipement) {
        return iVehiculeServices.assignToEquipement(idVehicule, idEquipement);
    }
    @PutMapping("/unassignToAgence/{idVehicule}/{idAgence}")
    vehicule unassignToAgence(@PathVariable long idVehicule, @PathVariable long idAgence) {
        return iVehiculeServices.unassignToAgence(idVehicule, idAgence);
    }

    @PutMapping("/unassignToEquipement/{idVehicule}/{idEquipement}")
    vehicule unassignToEquipement(@PathVariable long idVehicule, @PathVariable long idEquipement) {
        return iVehiculeServices.unassignToEquipement(idVehicule, idEquipement);
    }

    @PostMapping("/addVehiculeAndAssignToAgence/{idAgence}")
    vehicule addVehiculeAndAssignToAgence(@RequestBody vehicule vehicule, @PathVariable long idAgence) {
        return iVehiculeServices.addVehiculeAndAssignToAgence(vehicule, idAgence);
    }
    @GetMapping("Listbycateg/{categorie}")
    List<vehicule> afficherVehicules(@PathVariable categorieVehicule categorie) {
        return iVehiculeServices.getAllBycategorie(categorie);
    }
    @GetMapping("ListbycategAndtarif/{categorie}/{min}/{max}")
    List<vehicule> afficherVehiculesPartarif(@PathVariable categorieVehicule categorie, @PathVariable BigDecimal min, @PathVariable BigDecimal max) {
        return iVehiculeServices.getAllBycategorieandTarifJournalierBetween(categorie, min, max);
    }

    // ===================== Keywords (K1 a K10) =====================

    @Operation(summary = "K1 - vehicules d'une marque")
    @GetMapping("/recherche/marque/{marque}")
    public List<VehiculeResumeDTO> findByMarque(@PathVariable String marque) {
        return vehiculeServices.findByMarque(marque);
    }

    @Operation(summary = "K2 - vehicules d'une categorie et d'un statut")
    @GetMapping("/recherche/categorie/{categorie}/statut/{statut}")
    public List<VehiculeResumeDTO> findByCategorieAndStatut(@PathVariable categorieVehicule categorie, @PathVariable StatutVehicule statut) {
        return vehiculeServices.findByCategorieAndStatut(categorie, statut);
    }

    @Operation(summary = "K3 - tarif entre min et max (tri croissant)")
    @GetMapping("/recherche/tarif/{min}/{max}")
    public List<VehiculeResumeDTO> findByTarifBetween(@PathVariable BigDecimal min, @PathVariable BigDecimal max) {
        return vehiculeServices.findByTarifBetween(min, max);
    }

    @Operation(summary = "K4 - modele contenant un mot-cle (casse ignoree)")
    @GetMapping("/recherche/modele/{motCle}")
    public List<VehiculeResumeDTO> findByModeleContenant(@PathVariable String motCle) {
        return vehiculeServices.findByModeleContenant(motCle);
    }

    @Operation(summary = "K5 - vehicules d'une liste de categories (ex. SUV,BERLINE)")
    @GetMapping("/recherche/categories/{categories}")
    public List<VehiculeResumeDTO> findByCategories(@PathVariable List<categorieVehicule> categories) {
        return vehiculeServices.findByCategories(categories);
    }

    @Operation(summary = "K6 - l'immatriculation existe-t-elle deja ?")
    @GetMapping("/recherche/immatriculation/{immatriculation}/existe")
    public boolean existsByImmatriculation(@PathVariable String immatriculation) {
        return vehiculeServices.existsByImmatriculation(immatriculation);
    }

    @Operation(summary = "K7 - nombre de vehicules dans un statut")
    @GetMapping("/recherche/nombre/statut/{statut}")
    public long countByStatut(@PathVariable StatutVehicule statut) {
        return vehiculeServices.countByStatut(statut);
    }

    @Operation(summary = "K8 - les 3 vehicules les moins chers")
    @GetMapping("/recherche/top3-moins-chers")
    public List<VehiculeResumeDTO> findTop3MoinsChers() {
        return vehiculeServices.findTop3MoinsChers();
    }

    @Operation(summary = "K9 - vehicules d'une agence (par son id)")
    @GetMapping("/recherche/agence/{agenceId}")
    public List<VehiculeResumeDTO> findByAgence(@PathVariable Long agenceId) {
        return vehiculeServices.findByAgence(agenceId);
    }

    @Operation(summary = "K10 - vehicules sans agence")
    @GetMapping("/recherche/sans-agence")
    public List<VehiculeResumeDTO> findSansAgence() {
        return vehiculeServices.findSansAgence();
    }

    // ===================== Jointures JPQL (J1 a J8) =====================

    @Operation(summary = "J1 - vehicules des agences d'une ville")
    @GetMapping("/ville/{ville}")
    public List<VehiculeResumeDTO> findByVilleAgence(@PathVariable String ville) {
        return vehiculeServices.findByVilleAgence(ville);
    }

    @Operation(summary = "J2 - vehicules possedant un equipement donne")
    @GetMapping("/equipement/{libelle}")
    public List<VehiculeResumeDTO> findByEquipement(@PathVariable String libelle) {
        return vehiculeServices.findByEquipement(libelle);
    }

    @Operation(summary = "J3 - vehicules possedant au moins N equipements")
    @GetMapping("/equipements/min/{n}")
    public List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(@PathVariable long n) {
        return vehiculeServices.findAvecAuMoinsNEquipements(n);
    }

    @Operation(summary = "J4 - vehicules deja reserves par un client")
    @GetMapping("/client/{clientId}")
    public List<VehiculeResumeDTO> findReservesParClient(@PathVariable Long clientId) {
        return vehiculeServices.findReservesParClient(clientId);
    }

    @Operation(summary = "J5 - vehicules jamais reserves")
    @GetMapping("/jamais-reserves")
    public List<VehiculeResumeDTO> findJamaisReserves() {
        return vehiculeServices.findJamaisReserves();
    }

    @Operation(summary = "J6 - vehicules en maintenance a une date (format yyyy-MM-dd)")
    @GetMapping("/maintenance/{date}")
    public List<VehiculeResumeDTO> findEnMaintenanceLe(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return vehiculeServices.findEnMaintenanceLe(date);
    }

    // J7 : voir get/{id} (findById du service utilise findByIdAvecEquipements)

    @Operation(summary = "J8 - nombre de vehicules par agence")
    @GetMapping("/nombre-par-agence")
    public List<NbVehiculesAgenceDTO> compterParAgence() {
        return vehiculeServices.compterParAgence();
    }
}
