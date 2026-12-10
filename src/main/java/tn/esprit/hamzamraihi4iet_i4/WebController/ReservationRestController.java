package tn.esprit.hamzamraihi4iet_i4.WebController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.hamzamraihi4iet_i4.Domaine.Reservation;
import tn.esprit.hamzamraihi4iet_i4.Services.IReservationService;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "Reservation", description = "Gestion des reservations")
@RestController
@RequestMapping("reservations")
@RequiredArgsConstructor
public class ReservationRestController {

    private final IReservationService reservationService;

    @Operation(summary = "Ajouter une reservation")
    @PostMapping("add")
    public Reservation create(@RequestBody Reservation reservation) {
        return reservationService.create(reservation);
    }

    @Operation(summary = "Lister les reservations")
    @GetMapping
    public List<Reservation> findAll() {
        return reservationService.findAll();
    }

    @Operation(summary = "Afficher une reservation par son id")
    @GetMapping("{id}")
    public Reservation findById(@PathVariable("id") Long id) {
        return reservationService.findById(id);
    }

    @Operation(summary = "Modifier une reservation")
    @PutMapping("{id}")
    public Reservation update(@PathVariable("id") Long id, @RequestBody Reservation reservation) {
        return reservationService.update(id, reservation);
    }

    @Operation(summary = "Supprimer une reservation par son id")
    @DeleteMapping("{id}")
    public void deleteById(@PathVariable("id") Long id) {
        reservationService.deleteById(id);
    }

    @GetMapping("/afficherParDate")
    public List<Reservation> afficherReservationspardate(@RequestParam("date") LocalDate date) {
        return reservationService.afficherReservationspardate(date);
    }


}
