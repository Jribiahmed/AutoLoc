package tn.esprit.autoloc.autoloc.api.mapper;

import org.mapstruct.*;
import tn.esprit.autoloc.autoloc.api.domain.Paiement;
import tn.esprit.autoloc.autoloc.api.web.dto.*;

@Mapper(componentModel="spring", unmappedTargetPolicy=ReportingPolicy.ERROR)
public interface PaiementMapper {
    @Mapping(target="idContrat", source="contrat.idContrat")
    PaiementResponse toResponse(Paiement entity);

    @Mapping(target="idPaiement", ignore=true)
    @Mapping(target="contrat", ignore=true)
    Paiement toEntity(PaiementRequest request);

    @Mapping(target="idPaiement", ignore=true)
    @Mapping(target="contrat", ignore=true)
    void update(PaiementRequest request, @MappingTarget Paiement entity);
}
