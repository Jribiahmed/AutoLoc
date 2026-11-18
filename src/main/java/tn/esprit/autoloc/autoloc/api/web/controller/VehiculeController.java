package tn.esprit.autoloc.autoloc.api.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.api.domain.Vehicule;
import tn.esprit.autoloc.autoloc.api.service.VehiculeService;

import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
@RequiredArgsConstructor
@Tag(name = "Véhicules", description = "Gestion des véhicules AutoLoc")
public class VehiculeController {

    private final VehiculeService service;

    @GetMapping
    public List<Vehicule> lister() {
        return service.lister();
    }

    @GetMapping("/{id}")
    public Vehicule consulter(@PathVariable("id") Long id) {
        return service.consulter(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Vehicule ajouter(@RequestBody Vehicule vehicule) {
        return service.ajouter(vehicule);
    }

    @PutMapping("/{id}")
    public Vehicule modifier(@PathVariable("id") Long id,
                             @RequestBody Vehicule vehicule) {
        return service.modifier(id, vehicule);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable("id") Long id) {
        service.supprimer(id);
    }
}