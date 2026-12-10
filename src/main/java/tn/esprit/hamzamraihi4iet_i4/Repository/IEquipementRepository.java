package tn.esprit.hamzamraihi4iet_i4.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.hamzamraihi4iet_i4.Domaine.Equipement;

public interface IEquipementRepository extends JpaRepository<Equipement, Long> {
}
