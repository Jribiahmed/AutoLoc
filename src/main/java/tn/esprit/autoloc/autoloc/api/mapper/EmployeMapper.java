package tn.esprit.autoloc.autoloc.api.mapper;

import org.mapstruct.*;
import tn.esprit.autoloc.autoloc.api.domain.Employe;
import tn.esprit.autoloc.autoloc.api.web.dto.*;

@Mapper(componentModel="spring", unmappedTargetPolicy=ReportingPolicy.ERROR)
public interface EmployeMapper {
    @Mapping(target="idAgence", source="agence.idAgence")
    EmployeResponse toResponse(Employe entity);

    @Mapping(target="idEmploye", ignore=true)
    @Mapping(target="agence", ignore=true)
    Employe toEntity(EmployeRequest request);

    @Mapping(target="idEmploye", ignore=true)
    @Mapping(target="agence", ignore=true)
    void update(EmployeRequest request, @MappingTarget Employe entity);
}
