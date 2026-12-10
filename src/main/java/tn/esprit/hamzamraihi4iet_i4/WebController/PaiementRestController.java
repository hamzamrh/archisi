package tn.esprit.hamzamraihi4iet_i4.WebController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.hamzamraihi4iet_i4.Domaine.Paiement;
import tn.esprit.hamzamraihi4iet_i4.Services.IPaiementService;

import java.util.List;

@Tag(name = "Paiement", description = "Consultation des paiements (crees via leur contrat)")
@RestController
@RequestMapping("paiements")
@RequiredArgsConstructor
public class PaiementRestController {

    private final IPaiementService paiementService;

    @Operation(summary = "Lister les paiements")
    @GetMapping
    public List<Paiement> findAll() {
        return paiementService.findAll();
    }

    @Operation(summary = "Afficher un paiement par son id")
    @GetMapping("{id}")
    public Paiement findById(@PathVariable("id") Long id) {
        return paiementService.findById(id);
    }
}
