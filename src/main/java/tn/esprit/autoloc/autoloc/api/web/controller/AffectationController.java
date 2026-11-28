package tn.esprit.autoloc.autoloc.api.web.controller;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import tn.esprit.autoloc.autoloc.api.service.AffectationDtoService;
import tn.esprit.autoloc.autoloc.api.web.dto.*;

@RestController
@RequestMapping("/api/affectations")
@RequiredArgsConstructor
@Tag(name="Affectations")
public class AffectationController {
    private final AffectationDtoService service;

    @DeleteMapping("/employes/{id}/agence")
    public EmployeResponse desaffecterEmploye(@PathVariable("id") Long id) {
        return service.desaffecterEmploye(id);
    }

    @PutMapping("/employes/{id}/agences/{cibleId}")
    public EmployeResponse affecterEmploye(@PathVariable("id") Long id, @PathVariable("cibleId") Long cibleId) {
        return service.affecterEmploye(id, cibleId);
    }

    @PutMapping("/vehicules/{id}/agences/{cibleId}")
    public VehiculeResponse affecterVehicule(@PathVariable("id") Long id, @PathVariable("cibleId") Long cibleId) {
        return service.affecterVehicule(id, cibleId);
    }

    @PutMapping("/vehicules/{id}/equipements/{cibleId}")
    public VehiculeResponse affecterEquipement(@PathVariable("id") Long id, @PathVariable("cibleId") Long cibleId) {
        return service.affecterEquipement(id, cibleId);
    }

    @DeleteMapping("/vehicules/{id}/equipements/{cibleId}")
    public VehiculeResponse desaffecterEquipement(@PathVariable("id") Long id, @PathVariable("cibleId") Long cibleId) {
        return service.desaffecterEquipement(id, cibleId);
    }

    @PutMapping("/reservations/{id}/clients/{cibleId}")
    public ReservationResponse affecterClient(@PathVariable("id") Long id, @PathVariable("cibleId") Long cibleId) {
        return service.affecterClient(id, cibleId);
    }

    @PutMapping("/reservations/{id}/vehicules/{cibleId}")
    public ReservationResponse affecterVehiculeReservation(@PathVariable("id") Long id, @PathVariable("cibleId") Long cibleId) {
        return service.affecterVehiculeReservation(id, cibleId);
    }

    @PutMapping("/reservations/{id}/contrats/{cibleId}")
    public ReservationResponse affecterContrat(@PathVariable("id") Long id, @PathVariable("cibleId") Long cibleId) {
        return service.affecterContrat(id, cibleId);
    }

    @DeleteMapping("/reservations/{id}/contrat")
    public ReservationResponse desaffecterContrat(@PathVariable("id") Long id) {
        return service.desaffecterContrat(id);
    }

    @PutMapping("/maintenances/{id}/vehicules/{cibleId}")
    public MaintenanceResponse affecterVehiculeMaintenance(@PathVariable("id") Long id, @PathVariable("cibleId") Long cibleId) {
        return service.affecterVehiculeMaintenance(id, cibleId);
    }

    @PutMapping("/paiements/{id}/contrats/{cibleId}")
    public PaiementResponse affecterPaiement(@PathVariable("id") Long id, @PathVariable("cibleId") Long cibleId) {
        return service.affecterPaiement(id, cibleId);
    }
}
