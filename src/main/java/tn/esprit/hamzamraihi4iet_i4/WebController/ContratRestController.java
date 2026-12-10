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
import tn.esprit.hamzamraihi4iet_i4.Domaine.Contrat;
import tn.esprit.hamzamraihi4iet_i4.Services.IContratService;

import java.util.List;

@Tag(name = "Contrat", description = "Gestion des contrats de location")
@RestController
@RequestMapping("contrats")
@RequiredArgsConstructor
public class ContratRestController {

    private final IContratService contratService;

    @Operation(summary = "Ajouter un contrat")
    @PostMapping("add")
    public Contrat create(@RequestBody Contrat contrat) {
        return contratService.create(contrat);
    }

    @Operation(summary = "Lister les contrats")
    @GetMapping
    public List<Contrat> findAll() {
        return contratService.findAll();
    }

    @Operation(summary = "Afficher un contrat par son id")
    @GetMapping("{id}")
    public Contrat findById(@PathVariable("id") Long id) {
        return contratService.findById(id);
    }

    @Operation(summary = "Modifier un contrat")
    @PutMapping("{id}")
    public Contrat update(@PathVariable("id") Long id, @RequestBody Contrat contrat) {
        return contratService.update(id, contrat);
    }

    @Operation(summary = "Supprimer un contrat par son id")
    @DeleteMapping("{id}")
    public void deleteById(@PathVariable("id") Long id) {
        contratService.deleteById(id);
    }
}
