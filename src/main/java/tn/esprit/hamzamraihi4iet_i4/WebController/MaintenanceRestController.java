package tn.esprit.hamzamraihi4iet_i4.WebController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.hamzamraihi4iet_i4.Domaine.Maintenance;
import tn.esprit.hamzamraihi4iet_i4.Services.IMaintenanceService;
import tn.esprit.hamzamraihi4iet_i4.WebController.dto.MaintenanceDTO;

import java.util.List;

@Tag(name = "Maintenance", description = "Gestion des maintenances des vehicules")
@RestController
@RequestMapping("maintenances")
@RequiredArgsConstructor
public class MaintenanceRestController {

    private final IMaintenanceService maintenanceService;

    @Operation(summary = "Ajouter une maintenance")
    @PostMapping("add")
    public Maintenance create(@RequestBody Maintenance maintenance) {
        return maintenanceService.create(maintenance);
    }

    @Operation(summary = "Lister les maintenances")
    @GetMapping
    public List<Maintenance> findAll() {
        return maintenanceService.findAll();
    }

    @Operation(summary = "Afficher une maintenance par son id")
    @GetMapping("{id}")
    public MaintenanceDTO findById(@PathVariable("id") Long id) {
        return maintenanceService.findDtoById(id);
    }

    @Operation(summary = "Modifier une maintenance")
    @PutMapping("{id}")
    public Maintenance update(@PathVariable("id") Long id, @RequestBody Maintenance maintenance) {
        return maintenanceService.update(id, maintenance);
    }

    @Operation(summary = "Supprimer une maintenance par son id")
    @DeleteMapping("{id}")
    public void deleteById(@PathVariable("id") Long id) {
        maintenanceService.deleteById(id);
    }
}
