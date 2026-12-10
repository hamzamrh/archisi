package tn.esprit.hamzamraihi4iet_i4.Repository;

import org.springframework.aop.target.LazyInitTargetSource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.hamzamraihi4iet_i4.Domaine.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {
    @Query("""
SELECT res
    FROM Reservation res
    where :d < current date 
""")
    List<Reservation> afficherReservationspardate(@Param("d") LocalDate date);
}
