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
import tn.esprit.hamzamraihi4iet_i4.Domaine.Client;
import tn.esprit.hamzamraihi4iet_i4.Services.IClientService;

import java.util.List;

@Tag(name = "Client", description = "Gestion des clients")
@RestController
@RequestMapping("clients")
@RequiredArgsConstructor
public class ClientRestController {

    private final IClientService clientService;

    @Operation(summary = "Ajouter un client")
    @PostMapping("add")
    public Client create(@RequestBody Client client) {
        return clientService.create(client);
    }

    @Operation(summary = "Lister les clients")
    @GetMapping
    public List<Client> findAll() {
        return clientService.findAll();
    }

    @Operation(summary = "Afficher un client par son id")
    @GetMapping("{id}")
    public Client findById(@PathVariable("id") Long id) {
        return clientService.findById(id);
    }

    @Operation(summary = "Modifier un client")
    @PutMapping("{id}")
    public Client update(@PathVariable("id") Long id, @RequestBody Client client) {
        return clientService.update(id, client);
    }

    @Operation(summary = "Supprimer un client par son id")
    @DeleteMapping("{id}")
    public void deleteById(@PathVariable("id") Long id) {
        clientService.deleteById(id);
    }
}
