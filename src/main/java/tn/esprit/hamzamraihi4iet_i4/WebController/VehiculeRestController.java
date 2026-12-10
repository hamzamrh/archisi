package tn.esprit.hamzamraihi4iet_i4.WebController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.hamzamraihi4iet_i4.Domaine.StatutVehicule;
import tn.esprit.hamzamraihi4iet_i4.Domaine.Vehicule;
import tn.esprit.hamzamraihi4iet_i4.Domaine.categorieVehicule;
import tn.esprit.hamzamraihi4iet_i4.Services.IVehiculeService;
import tn.esprit.hamzamraihi4iet_i4.WebController.dto.NbVehiculesAgenceDTO;
import tn.esprit.hamzamraihi4iet_i4.WebController.dto.VehiculeRequestDTO;
import tn.esprit.hamzamraihi4iet_i4.WebController.dto.VehiculeResponseDTO;
import tn.esprit.hamzamraihi4iet_i4.WebController.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Tag(name = "Vehicule", description = "Gestion de la flotte de vehicules")
@RestController
@RequestMapping("vehicules")
@RequiredArgsConstructor
public class VehiculeRestController {

    private final IVehiculeService vehiculeService;

    @Operation(summary = "Ajouter un vehicule")
    @PostMapping
    public ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeService.create(dto));
    }

    @Operation(summary = "Lister les vehicules (format resume)")
    @GetMapping
    public List<VehiculeResumeDTO> findAll() {
        return vehiculeService.findAll();
    }

    @Operation(summary = "Afficher un vehicule par son id")
    @GetMapping("{id}")
    public VehiculeResponseDTO findById(@PathVariable("id") Long id) {
        return vehiculeService.findById(id);
    }

    @Operation(summary = "Modifier un vehicule")
    @PutMapping("{id}")
    public Vehicule update(@PathVariable("id") Long id, @RequestBody Vehicule vehicule) {
        return vehiculeService.update(id, vehicule);
    }

    @Operation(summary = "Supprimer un vehicule par son id")
    @DeleteMapping("{id}")
    public void deleteById(@PathVariable("id") Long id) {
        vehiculeService.deleteById(id);
    }

    @Operation(summary = "Affecter un vehicule a une agence")
    @PutMapping("{idVehicule}/{idAgence}")
    public Vehicule assignToAgence(@PathVariable("idVehicule") Long idVehicule, @PathVariable("idAgence") Long idAgence) {
        return vehiculeService.assignToAgence(idVehicule, idAgence);
    }

    @Operation(summary = "Affecter un equipement a un vehicule")
    @PutMapping("{idVehicule}/equipements/{idEquipement}")
    public Vehicule assignToEquipement(@PathVariable("idVehicule") Long idVehicule, @PathVariable("idEquipement") Long idEquipement) {
        return vehiculeService.assignToEquipement(idVehicule, idEquipement);
    }

    @Operation(summary = "Desaffecter un vehicule de son agence")
    @PutMapping("unassignToAgence/{idVehicule}/{idAgence}")
    public Vehicule unassignToAgence(@PathVariable("idVehicule") Long idVehicule, @PathVariable("idAgence") Long idAgence) {
        return vehiculeService.UnassignToAgence(idVehicule, idAgence);
    }

    @Operation(summary = "Retirer un equipement d'un vehicule")
    @PutMapping("UnassignToEquipement/{idVehicule}/{idEquipement}")
    public Vehicule unassignToEquipement(@PathVariable("idVehicule") Long idVehicule, @PathVariable("idEquipement") Long idEquipement) {
        return vehiculeService.UnassignToEquipement(idVehicule, idEquipement);
    }

    @Operation(summary = "Ajouter un vehicule et l'affecter a une agence")
    @PostMapping("addVehiculeAndAssignToAgence/{idAgence}")
    public Vehicule addVehiculeAndAssignToAgence(@RequestBody Vehicule vehicule, @PathVariable("idAgence") Long idAgence) {
        return vehiculeService.addVehiculeAndAssignToAgence(vehicule, idAgence);
    }

    @Operation(summary = "Vehicules d'une categorie")
    @GetMapping("listbycategorie/{categorie}")
    public List<Vehicule> afficherVehicules(@PathVariable("categorie") categorieVehicule categorie) {
        return vehiculeService.getAllBycategorie(categorie);
    }

    @Operation(summary = "Vehicules d'une categorie dans une tranche de tarif")
    @GetMapping("listbycategorieAndtarif/{categorie}/{min}/{max}")
    public List<Vehicule> afficherVehicules(@PathVariable("categorie") categorieVehicule categorie,
                                            @PathVariable("min") BigDecimal min,
                                            @PathVariable("max") BigDecimal max) {
        return vehiculeService.getAllByCatAndTarif(categorie, min, max);
    }

    @Operation(summary = "Vehicules reserves par un client (email)")
    @GetMapping("reserves/email/{email}")
    public List<VehiculeResumeDTO> afficherVehiculesReserves(@PathVariable("email") String email) {
        return vehiculeService.afficherVehiculesReserves(email);
    }

    @Operation(summary = "K1 - Vehicules d'une marque")
    @GetMapping("recherche/marque/{marque}")
    public List<VehiculeResumeDTO> findByMarque(@PathVariable("marque") String marque) {
        return vehiculeService.findByMarque(marque);
    }

    @Operation(summary = "K2 - Vehicules d'une categorie et d'un statut")
    @GetMapping("recherche/categorie/{categorie}/statut/{statut}")
    public List<VehiculeResumeDTO> findByCategorieAndStatut(@PathVariable("categorie") categorieVehicule categorie,
                                                            @PathVariable("statut") StatutVehicule statut) {
        return vehiculeService.findByCategorieAndStatut(categorie, statut);
    }

    @Operation(summary = "K3 - Tarif entre min et max, tri croissant")
    @GetMapping("recherche/tarif/{min}/{max}")
    public List<VehiculeResumeDTO> findByTarifEntre(@PathVariable("min") BigDecimal min, @PathVariable("max") BigDecimal max) {
        return vehiculeService.findByTarifEntre(min, max);
    }

    @Operation(summary = "K4 - Modele contenant un mot-cle (sans casse)")
    @GetMapping("recherche/modele/{motCle}")
    public List<VehiculeResumeDTO> findByModeleContenant(@PathVariable("motCle") String motCle) {
        return vehiculeService.findByModeleContenant(motCle);
    }

    @Operation(summary = "K5 - Vehicules d'une liste de categories (ex : SUV,BERLINE)")
    @GetMapping("recherche/categories/{categories}")
    public List<VehiculeResumeDTO> findByCategories(@PathVariable("categories") List<categorieVehicule> categories) {
        return vehiculeService.findByCategories(categories);
    }

    @Operation(summary = "K6 - Une immatriculation existe-t-elle deja ?")
    @GetMapping("recherche/existe/{immatriculation}")
    public boolean existeImmatriculation(@PathVariable("immatriculation") String immatriculation) {
        return vehiculeService.existeImmatriculation(immatriculation);
    }

    @Operation(summary = "K7 - Nombre de vehicules dans un statut")
    @GetMapping("recherche/compter/{statut}")
    public long compterParStatut(@PathVariable("statut") StatutVehicule statut) {
        return vehiculeService.compterParStatut(statut);
    }

    @Operation(summary = "K8 - Les 3 vehicules les moins chers")
    @GetMapping("recherche/top3-moins-chers")
    public List<VehiculeResumeDTO> findTop3MoinsChers() {
        return vehiculeService.findTop3MoinsChers();
    }

    @Operation(summary = "K9 - Vehicules d'une agence")
    @GetMapping("recherche/agence/{agenceId}")
    public List<VehiculeResumeDTO> findByAgence(@PathVariable("agenceId") Long agenceId) {
        return vehiculeService.findByAgence(agenceId);
    }

    @Operation(summary = "K10 - Vehicules sans agence")
    @GetMapping("recherche/sans-agence")
    public List<VehiculeResumeDTO> findSansAgence() {
        return vehiculeService.findSansAgence();
    }

    @Operation(summary = "J1 - Vehicules des agences d'une ville")
    @GetMapping("ville/{ville}")
    public List<VehiculeResumeDTO> findByVilleAgence(@PathVariable("ville") String ville) {
        return vehiculeService.findByVilleAgence(ville);
    }

    @Operation(summary = "J2 - Vehicules possedant un equipement")
    @GetMapping("equipement/{libelle}")
    public List<VehiculeResumeDTO> findByEquipement(@PathVariable("libelle") String libelle) {
        return vehiculeService.findByEquipement(libelle);
    }

    @Operation(summary = "J3 - Vehicules avec au moins N equipements")
    @GetMapping("equipements/min/{n}")
    public List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(@PathVariable("n") long n) {
        return vehiculeService.findAvecAuMoinsNEquipements(n);
    }

    @Operation(summary = "J4 - Vehicules deja reserves par un client")
    @GetMapping("reserves/client/{clientId}")
    public List<VehiculeResumeDTO> findReservesParClient(@PathVariable("clientId") Long clientId) {
        return vehiculeService.findReservesParClient(clientId);
    }

    @Operation(summary = "J5 - Vehicules jamais reserves")
    @GetMapping("jamais-reserves")
    public List<VehiculeResumeDTO> findJamaisReserves() {
        return vehiculeService.findJamaisReserves();
    }

    @Operation(summary = "J6 - Vehicules en maintenance a une date (AAAA-MM-JJ)")
    @GetMapping("maintenance/{date}")
    public List<VehiculeResumeDTO> findEnMaintenanceLe(@PathVariable("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return vehiculeService.findEnMaintenanceLe(date);
    }

    @Operation(summary = "J8 - Nombre de vehicules par agence")
    @GetMapping("nb-par-agence")
    public List<NbVehiculesAgenceDTO> compterParAgence() {
        return vehiculeService.compterParAgence();
    }
}