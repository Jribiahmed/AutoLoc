package tn.esprit.autoloc.autoloc.api.mapper;

import org.mapstruct.*;
import tn.esprit.autoloc.autoloc.api.domain.Maintenance;
import tn.esprit.autoloc.autoloc.api.web.dto.*;

@Mapper(componentModel="spring", unmappedTargetPolicy=ReportingPolicy.ERROR)
public interface MaintenanceMapper {
    @Mapping(target="idVehicule", source="vehicule.idVehicule")
    MaintenanceResponse toResponse(Maintenance entity);

    @Mapping(target="idMaintenance", ignore=true)
    @Mapping(target="vehicule", ignore=true)
    Maintenance toEntity(MaintenanceRequest request);

    @Mapping(target="idMaintenance", ignore=true)
    @Mapping(target="vehicule", ignore=true)
    void update(MaintenanceRequest request, @MappingTarget Maintenance entity);
}
