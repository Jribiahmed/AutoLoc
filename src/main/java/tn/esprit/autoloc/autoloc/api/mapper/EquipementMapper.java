package tn.esprit.autoloc.autoloc.api.mapper;

import org.mapstruct.*;
import tn.esprit.autoloc.autoloc.api.domain.Equipement;
import tn.esprit.autoloc.autoloc.api.web.dto.*;

@Mapper(componentModel="spring", unmappedTargetPolicy=ReportingPolicy.ERROR)
public interface EquipementMapper {
    @Mapping(target="idsVehicules", expression="java(entity.getVehicules().stream().map(item -> item.getIdVehicule()).toList())")
    EquipementResponse toResponse(Equipement entity);

    @Mapping(target="idEquipement", ignore=true)
    @Mapping(target="vehicules", ignore=true)
    Equipement toEntity(EquipementRequest request);

    @Mapping(target="idEquipement", ignore=true)
    @Mapping(target="vehicules", ignore=true)
    void update(EquipementRequest request, @MappingTarget Equipement entity);
}
