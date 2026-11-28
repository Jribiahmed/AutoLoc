package tn.esprit.autoloc.autoloc.api.mapper;

import org.mapstruct.*;
import tn.esprit.autoloc.autoloc.api.domain.Reservation;
import tn.esprit.autoloc.autoloc.api.web.dto.*;

@Mapper(componentModel="spring", unmappedTargetPolicy=ReportingPolicy.ERROR)
public interface ReservationMapper {
    @Mapping(target="idClient", source="client.idClient")
    @Mapping(target="idVehicule", source="vehicule.idVehicule")
    @Mapping(target="idContrat", source="contrat.idContrat")
    ReservationResponse toResponse(Reservation entity);

    @Mapping(target="idReservation", ignore=true)
    @Mapping(target="client", ignore=true)
    @Mapping(target="vehicule", ignore=true)
    @Mapping(target="contrat", ignore=true)
    Reservation toEntity(ReservationRequest request);

    @Mapping(target="idReservation", ignore=true)
    @Mapping(target="client", ignore=true)
    @Mapping(target="vehicule", ignore=true)
    @Mapping(target="contrat", ignore=true)
    void update(ReservationRequest request, @MappingTarget Reservation entity);
}
