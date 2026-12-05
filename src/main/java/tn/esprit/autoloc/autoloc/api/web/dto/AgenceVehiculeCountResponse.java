package tn.esprit.autoloc.autoloc.api.web.dto;

public record AgenceVehiculeCountResponse(
        Long idAgence,
        String nomAgence,
        Long nombreVehicules
) {
}