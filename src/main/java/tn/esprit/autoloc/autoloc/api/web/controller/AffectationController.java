package tn.esprit.autoloc.autoloc.api.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.api.service.AffectationService;

@RestController
@RequestMapping("/api/affectations")
@RequiredArgsConstructor
@Tag(name = "Affectations", description = "Gestion des associations AutoLoc")
public class AffectationController {

    private final AffectationService service;

    public record Resultat(String message, Long idElement) {
    }

    @DeleteMapping("/employes/{idEmploye}/agence")
    @Operation(summary = "Désaffecter un employé de son agence")
    public Resultat desaffecterEmploye(
            @PathVariable("idEmploye") Long idEmploye
    ) {
        service.desaffecterEmploye(idEmploye);
        return new Resultat("Employé désaffecté", idEmploye);
    }

    @PutMapping("/employes/{idEmploye}/agences/{idAgence}")
    @Operation(summary = "Affecter un employé à une agence")
    public Resultat affecterEmploye(
            @PathVariable("idEmploye") Long idEmploye,
            @PathVariable("idAgence") Long idAgence
    ) {
        service.affecterEmploye(idEmploye, idAgence);
        return new Resultat("Employé affecté à l'agence", idEmploye);
    }

    @PutMapping("/vehicules/{idVehicule}/agences/{idAgence}")
    @Operation(summary = "Affecter un véhicule à une agence")
    public Resultat affecterVehicule(
            @PathVariable("idVehicule") Long idVehicule,
            @PathVariable("idAgence") Long idAgence
    ) {
        service.affecterVehicule(idVehicule, idAgence);
        return new Resultat("Véhicule affecté à l'agence", idVehicule);
    }

    @PutMapping("/vehicules/{idVehicule}/equipements/{idEquipement}")
    @Operation(summary = "Ajouter un équipement à un véhicule")
    public Resultat affecterEquipement(
            @PathVariable("idVehicule") Long idVehicule,
            @PathVariable("idEquipement") Long idEquipement
    ) {
        service.affecterEquipement(idVehicule, idEquipement);
        return new Resultat("Équipement ajouté au véhicule", idVehicule);
    }

    @DeleteMapping("/vehicules/{idVehicule}/equipements/{idEquipement}")
    @Operation(summary = "Retirer un équipement d'un véhicule")
    public Resultat desaffecterEquipement(
            @PathVariable("idVehicule") Long idVehicule,
            @PathVariable("idEquipement") Long idEquipement
    ) {
        service.desaffecterEquipement(idVehicule, idEquipement);
        return new Resultat("Équipement retiré du véhicule", idVehicule);
    }
}