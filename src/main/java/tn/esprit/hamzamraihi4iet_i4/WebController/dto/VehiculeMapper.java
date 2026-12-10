package tn.esprit.hamzamraihi4iet_i4.WebController.dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.hamzamraihi4iet_i4.Domaine.Equipement;
import tn.esprit.hamzamraihi4iet_i4.Domaine.Vehicule;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    @Mapping(target = "nomAgence", source = "agence.nom")
    @Mapping(target = "libellesEquipements", source = "equipements")
    VehiculeResponseDTO toDto(Vehicule vehicule);

    VehiculeResumeDTO toResumeDto(Vehicule vehicule);

    List<VehiculeResumeDTO> toResumeDtoList(List<Vehicule> vehicules);

    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "statut", constant = "DISPONIBLE")
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "maintenances", ignore = true)
    Vehicule toEntity(VehiculeRequestDTO dto);

    default String toLibelle(Equipement equipement) {
        return equipement.getLibelle();
    }
}