package tn.esprit.autoloc.autoloc.api.mapper;

import org.mapstruct.*;
import tn.esprit.autoloc.autoloc.api.domain.Client;
import tn.esprit.autoloc.autoloc.api.web.dto.*;

@Mapper(componentModel="spring", unmappedTargetPolicy=ReportingPolicy.ERROR)
public interface ClientMapper {
    @Mapping(target="idsReservations", expression="java(entity.getReservations().stream().map(item -> item.getIdReservation()).toList())")
    ClientResponse toResponse(Client entity);

    @Mapping(target="idClient", ignore=true)
    @Mapping(target="reservations", ignore=true)
    Client toEntity(ClientRequest request);

    @Mapping(target="idClient", ignore=true)
    @Mapping(target="reservations", ignore=true)
    void update(ClientRequest request, @MappingTarget Client entity);
}
