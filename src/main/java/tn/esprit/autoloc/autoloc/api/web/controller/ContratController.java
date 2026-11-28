package tn.esprit.autoloc.autoloc.api.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.api.service.ContratService;
import tn.esprit.autoloc.autoloc.api.web.dto.*;
import java.util.List;

@RestController
@RequestMapping("/api/contrats")
@RequiredArgsConstructor
@Tag(name="Contrat")
public class ContratController {
    private final ContratService service;

    @GetMapping
    public List<ContratResponse> lister() { return service.lister(); }

    @GetMapping("/{id}")
    public ContratResponse consulter(@PathVariable("id") Long id) { return service.consulter(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContratResponse ajouter(@Valid @RequestBody ContratRequest request) { return service.ajouter(request); }

    @PutMapping("/{id}")
    public ContratResponse modifier(@PathVariable("id") Long id, @Valid @RequestBody ContratRequest request) {
        return service.modifier(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable("id") Long id) { service.supprimer(id); }
}
