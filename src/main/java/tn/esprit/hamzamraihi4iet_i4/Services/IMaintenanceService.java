package tn.esprit.hamzamraihi4iet_i4.Services;

import tn.esprit.hamzamraihi4iet_i4.Domaine.Maintenance;
import tn.esprit.hamzamraihi4iet_i4.WebController.dto.MaintenanceDTO;

import java.util.List;

public interface IMaintenanceService {

    Maintenance create(Maintenance maintenance);

    Maintenance findById(Long id);

    MaintenanceDTO findDtoById(Long id);

    List<Maintenance> findAll();

    Maintenance update(Long id, Maintenance maintenance);

    void deleteById(Long id);
}
