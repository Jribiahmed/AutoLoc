package tn.esprit.autoloc.autoloc.api.mapper;

import org.mapstruct.*;
import tn.esprit.autoloc.autoloc.api.domain.Contrat;
import tn.esprit.autoloc.autoloc.api.web.dto.*;

@Mapper(componentModel="spring", unmappedTargetPolicy=ReportingPolicy.ERROR)
public interface ContratMapper {
    @Mapping(target="idsPaiements", expression="java(entity.getPaiements().stream().map(item -> item.getIdPaiement()).toList())")
    @Mapping(target="idReservation", source="reservation.idReservation")
    ContratResponse toResponse(Contrat entity);

    @Mapping(target="idContrat", ignore=true)
    @Mapping(target="paiements", ignore=true)
    @Mapping(target="reservation", ignore=true)
    Contrat toEntity(ContratRequest request);

    @Mapping(target="idContrat", ignore=true)
    @Mapping(target="paiements", ignore=true)
    @Mapping(target="reservation", ignore=true)
    void update(ContratRequest request, @MappingTarget Contrat entity);
}
