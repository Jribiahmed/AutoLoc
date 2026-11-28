package tn.esprit.autoloc.autoloc.api.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.api.service.PaiementService;
import tn.esprit.autoloc.autoloc.api.web.dto.*;
import java.util.List;

@RestController
@RequestMapping("/api/paiements")
@RequiredArgsConstructor
@Tag(name="Paiement")
public class PaiementController {
    private final PaiementService service;

    @GetMapping
    public List<PaiementResponse> lister() { return service.lister(); }

    @GetMapping("/{id}")
    public PaiementResponse consulter(@PathVariable("id") Long id) { return service.consulter(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PaiementResponse ajouter(@Valid @RequestBody PaiementRequest request) { return service.ajouter(request); }

    @PutMapping("/{id}")
    public PaiementResponse modifier(@PathVariable("id") Long id, @Valid @RequestBody PaiementRequest request) {
        return service.modifier(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable("id") Long id) { service.supprimer(id); }
}
