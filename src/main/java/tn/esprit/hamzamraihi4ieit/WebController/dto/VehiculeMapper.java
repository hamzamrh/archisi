package tn.esprit.hamzamraihi4ieit.WebController.dto;

import org.mapstruct.BeanMapping;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.hamzamraihi4ieit.domaine.Equipements;
import tn.esprit.hamzamraihi4ieit.domaine.vehicule;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {


    @Mapping(target = "nomAgence", source = "agence.nomAgence")
    @Mapping(target = "libellesEquipements", source = "equipements")
    VehiculeResponseDTO toDto(vehicule vehicule);


    VehiculeResumeDTO toResumeDto(vehicule vehicule);

    List<VehiculeResumeDTO> toResumeDtoList(List<vehicule> vehicules);


    @BeanMapping(builder = @Builder(disableBuilder = true))
    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "statut", constant = "DISPONIBLE")
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "maintenances", ignore = true)
    vehicule toEntity(VehiculeRequestDTO dto);


    default String toLibelle(Equipements equipement) {
        return equipement.getLibelle();
    }
}
