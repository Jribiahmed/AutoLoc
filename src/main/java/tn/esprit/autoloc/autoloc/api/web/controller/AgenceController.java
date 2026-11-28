package tn.esprit.autoloc.autoloc.api.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.api.service.AgenceService;
import tn.esprit.autoloc.autoloc.api.web.dto.*;
import java.util.List;

@RestController
@RequestMapping("/api/agences")
@RequiredArgsConstructor
@Tag(name="Agence")
public class AgenceController {
    private final AgenceService service;

    @GetMapping
    public List<AgenceResponse> lister() { return service.lister(); }

    @GetMapping("/{id}")
    public AgenceResponse consulter(@PathVariable("id") Long id) { return service.consulter(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AgenceResponse ajouter(@Valid @RequestBody AgenceRequest request) { return service.ajouter(request); }

    @PutMapping("/{id}")
    public AgenceResponse modifier(@PathVariable("id") Long id, @Valid @RequestBody AgenceRequest request) {
        return service.modifier(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable("id") Long id) { service.supprimer(id); }
}
