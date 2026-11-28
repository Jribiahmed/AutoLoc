package tn.esprit.autoloc.autoloc.api.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.api.service.EquipementService;
import tn.esprit.autoloc.autoloc.api.web.dto.*;
import java.util.List;

@RestController
@RequestMapping("/api/equipements")
@RequiredArgsConstructor
@Tag(name="Equipement")
public class EquipementController {
    private final EquipementService service;

    @GetMapping
    public List<EquipementResponse> lister() { return service.lister(); }

    @GetMapping("/{id}")
    public EquipementResponse consulter(@PathVariable("id") Long id) { return service.consulter(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EquipementResponse ajouter(@Valid @RequestBody EquipementRequest request) { return service.ajouter(request); }

    @PutMapping("/{id}")
    public EquipementResponse modifier(@PathVariable("id") Long id, @Valid @RequestBody EquipementRequest request) {
        return service.modifier(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable("id") Long id) { service.supprimer(id); }
}
