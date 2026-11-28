package tn.esprit.autoloc.autoloc.api.mapper;

import org.mapstruct.*;
import tn.esprit.autoloc.autoloc.api.domain.Agence;
import tn.esprit.autoloc.autoloc.api.web.dto.*;

@Mapper(componentModel="spring", unmappedTargetPolicy=ReportingPolicy.ERROR)
public interface AgenceMapper {
    @Mapping(target="idsVehicules", expression="java(entity.getVehicules().stream().map(item -> item.getIdVehicule()).toList())")
    @Mapping(target="idsEmployes", expression="java(entity.getEmployes().stream().map(item -> item.getIdEmploye()).toList())")
    AgenceResponse toResponse(Agence entity);

    @Mapping(target="idAgence", ignore=true)
    @Mapping(target="vehicules", ignore=true)
    @Mapping(target="employes", ignore=true)
    Agence toEntity(AgenceRequest request);

    @Mapping(target="idAgence", ignore=true)
    @Mapping(target="vehicules", ignore=true)
    @Mapping(target="employes", ignore=true)
    void update(AgenceRequest request, @MappingTarget Agence entity);
}
