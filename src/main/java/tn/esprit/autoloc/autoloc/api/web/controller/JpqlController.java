package tn.esprit.autoloc.autoloc.api.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tn.esprit.autoloc.autoloc.api.service.JpqlService;

import tn.esprit.autoloc.autoloc.api.web.dto.AgenceVehiculeCountResponse;
import tn.esprit.autoloc.autoloc.api.web.dto.ClientReservationCountResponse;
import tn.esprit.autoloc.autoloc.api.web.dto.ReservationResponse;
import tn.esprit.autoloc.autoloc.api.web.dto.VehiculeResponse;

import java.util.List;

@RestController
@RequestMapping("/api/jpql")
@RequiredArgsConstructor
@Tag(name = "Atelier JPQL")
public class JpqlController {

    private final JpqlService service;

    @GetMapping("/agences/{idAgence}/vehicules")
    @Operation(summary = "1 - Vehicules d'une agence")
    public List<VehiculeResponse> getVehiculesByAgence(
            @PathVariable("idAgence") Long idAgence
    ) {
        return service.getVehiculesByAgence(idAgence);
    }

    @GetMapping("/clients/{idClient}/reservations")
    @Operation(summary = "2 - Reservations d'un client")
    public List<ReservationResponse> getReservationsByClient(
            @PathVariable("idClient") Long idClient
    ) {
        return service.getReservationsByClient(idClient);
    }

    @GetMapping("/statistiques/vehicules-par-agence")
    @Operation(summary = "3 - Nombre de vehicules par agence")
    public List<AgenceVehiculeCountResponse>
    countVehiculesByAgence() {
        return service.countVehiculesByAgence();
    }

    @GetMapping("/statistiques/reservations-par-client")
    @Operation(summary = "4 - Nombre de reservations par client")
    public List<ClientReservationCountResponse>
    countReservationsByClient() {
        return service.countReservationsByClient();
    }
}