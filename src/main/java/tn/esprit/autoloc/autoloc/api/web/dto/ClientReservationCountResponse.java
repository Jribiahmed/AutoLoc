package tn.esprit.autoloc.autoloc.api.web.dto;

public record ClientReservationCountResponse(
        Long idClient,
        String nom,
        String prenom,
        Long nombreReservations
) {
}