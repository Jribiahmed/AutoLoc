package tn.esprit.autoloc.autoloc.api.mapper;

import org.mapstruct.*;
import tn.esprit.autoloc.autoloc.api.domain.Vehicule;
import tn.esprit.autoloc.autoloc.api.web.dto.*;

@Mapper(componentModel="spring", unmappedTargetPolicy=ReportingPolicy.ERROR)
public interface VehiculeMapper {
    @Mapping(target="idAgence", source="agence.idAgence")
    @Mapping(target="idsEquipements", expression="java(entity.getEquipements().stream().map(item -> item.getIdEquipement()).toList())")
    @Mapping(target="idsMaintenances", expression="java(entity.getMaintenances().stream().map(item -> item.getIdMaintenance()).toList())")
    VehiculeResponse toResponse(Vehicule entity);

    @Mapping(target="idVehicule", ignore=true)
    @Mapping(target="agence", ignore=true)
    @Mapping(target="equipements", ignore=true)
    @Mapping(target="maintenances", ignore=true)
    Vehicule toEntity(VehiculeRequest request);

    @Mapping(target="idVehicule", ignore=true)
    @Mapping(target="agence", ignore=true)
    @Mapping(target="equipements", ignore=true)
    @Mapping(target="maintenances", ignore=true)
    void update(VehiculeRequest request, @MappingTarget Vehicule entity);
}
