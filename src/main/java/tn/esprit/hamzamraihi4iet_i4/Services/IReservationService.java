package tn.esprit.hamzamraihi4iet_i4.Services;

import org.springframework.data.repository.query.Param;
import tn.esprit.hamzamraihi4iet_i4.Domaine.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {

    Reservation create(Reservation reservation);

    Reservation findById(Long id);

    List<Reservation> findAll();

    Reservation update(Long id, Reservation reservation);

    void deleteById(Long id);

    List<Reservation> afficherReservationspardate(@Param("d") LocalDate date);
}
