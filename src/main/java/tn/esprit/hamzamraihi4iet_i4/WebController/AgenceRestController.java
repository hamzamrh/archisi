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
import tn.esprit.hamzamraihi4iet_i4.Domaine.Agence;
import tn.esprit.hamzamraihi4iet_i4.Services.IAgenceService;

import java.util.List;

@Tag(name = "Agence", description = "Gestion des agences")
@RestController
@RequestMapping("agences")
@RequiredArgsConstructor
public class AgenceRestController {

    private final IAgenceService agenceService;

    @Operation(summary = "Ajouter une agence")
    @PostMapping("add")
    public Agence create(@RequestBody Agence agence) {
        return agenceService.create(agence);
    }

    @Operation(summary = "Lister les agences")
    @GetMapping
    public List<Agence> findAll() {
        return agenceService.findAll();
    }

    @Operation(summary = "Afficher une agence par son id")
    @GetMapping("{id}")
    public Agence findById(@PathVariable("id") Long id) {
        return agenceService.findById(id);
    }

    @Operation(summary = "Modifier une agence")
    @PutMapping("{id}")
    public Agence update(@PathVariable("id") Long id, @RequestBody Agence agence) {
        return agenceService.update(id, agence);
    }

    @Operation(summary = "Supprimer une agence par son id")
    @DeleteMapping("{id}")
    public void deleteById(@PathVariable("id") Long id) {
        agenceService.deleteById(id);
    }
}
