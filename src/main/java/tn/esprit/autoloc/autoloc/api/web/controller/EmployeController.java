package tn.esprit.autoloc.autoloc.api.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.api.service.EmployeService;
import tn.esprit.autoloc.autoloc.api.web.dto.*;
import java.util.List;

@RestController
@RequestMapping("/api/employes")
@RequiredArgsConstructor
@Tag(name="Employe")
public class EmployeController {
    private final EmployeService service;

    @GetMapping
    public List<EmployeResponse> lister() { return service.lister(); }

    @GetMapping("/{id}")
    public EmployeResponse consulter(@PathVariable("id") Long id) { return service.consulter(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeResponse ajouter(@Valid @RequestBody EmployeRequest request) { return service.ajouter(request); }

    @PutMapping("/{id}")
    public EmployeResponse modifier(@PathVariable("id") Long id, @Valid @RequestBody EmployeRequest request) {
        return service.modifier(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable("id") Long id) { service.supprimer(id); }
}
