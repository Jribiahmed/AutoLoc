package tn.esprit.autoloc.autoloc.api.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.autoloc.api.domain.CategorieVehicule;
import tn.esprit.autoloc.autoloc.api.service.RechercheService;

import tn.esprit.autoloc.autoloc.api.web.dto.AgenceResponse;
import tn.esprit.autoloc.autoloc.api.web.dto.MaintenanceResponse;
import tn.esprit.autoloc.autoloc.api.web.dto.ReservationResponse;
import tn.esprit.autoloc.autoloc.api.web.dto.VehiculeResponse;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/recherches")
@RequiredArgsConstructor
@Tag(name = "Recherches Keywords")
public class RechercheController {

    private final RechercheService service;

    @GetMapping("/vehicules/marque")
    @Operation(summary = "1 - Vehicules par marque exacte")
    public List<VehiculeResponse> parMarque(
            @RequestParam("marque") String marque
    ) {
        return service.parMarque(marque);
    }

    @GetMapping("/vehicules/categorie")
    @Operation(summary = "2 - Vehicules par categorie")
    public List<VehiculeResponse> parCategorie(
            @RequestParam("categorie") CategorieVehicule categorie
    ) {
        return service.parCategorie(categorie);
    }

    @GetMapping("/vehicules/disponibles")
    @Operation(summary = "3 - Vehicules disponibles")
    public List<VehiculeResponse> disponibles() {
        return service.disponibles();
    }

    @GetMapping("/agences/ville")
    @Operation(summary = "4 - Agences par ville")
    public List<AgenceResponse> agencesParVille(
            @RequestParam("ville") String ville
    ) {
        return service.agencesParVille(ville);
    }

    @GetMapping("/vehicules/marque-contient")
    @Operation(summary = "5 - Marque contenant une chaine")
    public List<VehiculeResponse> marqueContient(
            @RequestParam("texte") String texte
    ) {
        return service.marqueContient(texte);
    }

    @GetMapping("/vehicules/modele-commence")
    @Operation(summary = "6 - Modele commencant par une chaine")
    public List<VehiculeResponse> modeleCommence(
            @RequestParam("prefixe") String prefixe
    ) {
        return service.modeleCommencePar(prefixe);
    }

    @GetMapping("/agences/nom-termine")
    @Operation(summary = "7 - Nom agence se terminant par une chaine")
    public List<AgenceResponse> nomAgenceTermine(
            @RequestParam("suffixe") String suffixe
    ) {
        return service.nomAgenceTerminePar(suffixe);
    }

    @GetMapping("/vehicules/tarif-superieur-100")
    @Operation(summary = "8 - Tarif strictement superieur a 100")
    public List<VehiculeResponse> tarifSuperieur100() {
        return service.tarifSuperieur100();
    }

    @GetMapping("/vehicules/tarif-inferieur-50")
    @Operation(summary = "9 - Tarif strictement inferieur a 50")
    public List<VehiculeResponse> tarifInferieur50() {
        return service.tarifInferieur50();
    }

    @GetMapping("/vehicules/tarif-minimum-80")
    @Operation(summary = "10 - Tarif superieur ou egal a 80")
    public List<VehiculeResponse> tarifMinimum80() {
        return service.tarifSuperieurOuEgal80();
    }

    @GetMapping("/vehicules/marque-disponible")
    @Operation(summary = "11 - Marque ET statut DISPONIBLE")
    public List<VehiculeResponse> marqueDisponible(
            @RequestParam("marque") String marque
    ) {
        return service.marqueDisponible(marque);
    }

    @GetMapping("/vehicules/suv-ou-berline")
    @Operation(summary = "12 - Categorie SUV OU BERLINE")
    public List<VehiculeResponse> suvOuBerline() {
        return service.suvOuBerline();
    }

    @GetMapping("/vehicules/marque-tarif-inferieur-100")
    @Operation(summary = "13 - Marque ET tarif inferieur a 100")
    public List<VehiculeResponse> marqueTarifInferieur100(
            @RequestParam("marque") String marque
    ) {
        return service.marqueTarifInferieur100(marque);
    }

    @GetMapping("/reservations/debut-apres")
    @Operation(summary = "14 - Reservations debutant apres une date")
    public List<ReservationResponse> reservationsDebutApres(
            @RequestParam("date")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date
    ) {
        return service.reservationsDebutApres(date);
    }

    @GetMapping("/reservations/fin-avant")
    @Operation(summary = "15 - Reservations finissant avant une date")
    public List<ReservationResponse> reservationsFinAvant(
            @RequestParam("date")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date
    ) {
        return service.reservationsFinAvant(date);
    }

    @GetMapping("/maintenances/fin-entre")
    @Operation(summary = "16 - Maintenances finissant entre deux dates")
    public List<MaintenanceResponse> maintenancesFinEntre(
            @RequestParam("debut")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate debut,

            @RequestParam("fin")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fin
    ) {
        return service.maintenancesFinEntre(debut, fin);
    }

    @GetMapping("/vehicules/disponibles-tarif-croissant")
    @Operation(summary = "17 - Disponibles par tarif croissant")
    public List<VehiculeResponse> disponiblesTarifCroissant() {
        return service.disponiblesTarifCroissant();
    }

    @GetMapping("/vehicules/tarif-decroissant")
    @Operation(summary = "18 - Vehicules par tarif decroissant")
    public List<VehiculeResponse> tarifDecroissant() {
        return service.tarifDecroissant();
    }
}