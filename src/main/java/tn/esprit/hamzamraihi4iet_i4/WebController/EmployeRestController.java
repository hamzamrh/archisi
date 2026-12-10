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
import tn.esprit.hamzamraihi4iet_i4.Domaine.Employe;
import tn.esprit.hamzamraihi4iet_i4.Services.IEmployeService;

import java.util.List;

@Tag(name = "Employe", description = "Gestion des employes des agences")
@RestController
@RequestMapping("employes")
@RequiredArgsConstructor
public class EmployeRestController {

    private final IEmployeService employeService;

    @Operation(summary = "Ajouter un employe")
    @PostMapping("add")
    public Employe create(@RequestBody Employe employe) {
        return employeService.create(employe);
    }

    @Operation(summary = "Lister les employes")
    @GetMapping
    public List<Employe> findAll() {
        return employeService.findAll();
    }

    @Operation(summary = "Afficher un employe par son id")
    @GetMapping("{id}")
    public Employe findById(@PathVariable("id") Long id) {
        return employeService.findById(id);
    }

    @Operation(summary = "Modifier un employe")
    @PutMapping("{id}")
    public Employe update(@PathVariable("id") Long id, @RequestBody Employe employe) {
        return employeService.update(id, employe);
    }

    @Operation(summary = "Supprimer un employe par son id")
    @DeleteMapping("{id}")
    public void deleteById(@PathVariable("id") Long id) {
        employeService.deleteById(id);
    }
}
