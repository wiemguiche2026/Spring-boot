package tn.esprit.wiemguiche4cce2.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.wiemguiche4cce2.Domain.Vehicule;
import tn.esprit.wiemguiche4cce2.web.controller.dto.VehiculeDTO;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {
    @Mapping(source = "tarifJournaliser", target = "tarif")
    @Mapping(source = "agence.nom", target = "nomAgence")
    VehiculeDTO toDto(Vehicule vehicule);

    @Mapping(source = "tarif", target = "tarifJournaliser")
    @Mapping(source = "nomAgence", target = "agence.nom")
    Vehicule toEntity(VehiculeDTO vehiculeDTO);
}
