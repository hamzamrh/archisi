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
import tn.esprit.hamzamraihi4iet_i4.Domaine.Equipement;
import tn.esprit.hamzamraihi4iet_i4.Services.IEquipementService;

import java.util.List;

@Tag(name = "Equipement", description = "Gestion des equipements des vehicules")
@RestController
@RequestMapping("equipements")
@RequiredArgsConstructor
public class EquipementRestController {

    private final IEquipementService equipementService;

    @Operation(summary = "Ajouter un equipement")
    @PostMapping("add")
    public Equipement create(@RequestBody Equipement equipement) {
        return equipementService.create(equipement);
    }

    @Operation(summary = "Lister les equipements")
    @GetMapping
    public List<Equipement> findAll() {
        return equipementService.findAll();
    }

    @Operation(summary = "Afficher un equipement par son id")
    @GetMapping("{id}")
    public Equipement findById(@PathVariable("id") Long id) {
        return equipementService.findById(id);
    }

    @Operation(summary = "Modifier un equipement")
    @PutMapping("{id}")
    public Equipement update(@PathVariable("id") Long id, @RequestBody Equipement equipement) {
        return equipementService.update(id, equipement);
    }

    @Operation(summary = "Supprimer un equipement par son id")
    @DeleteMapping("{id}")
    public void deleteById(@PathVariable("id") Long id) {
        equipementService.deleteById(id);
    }
}
