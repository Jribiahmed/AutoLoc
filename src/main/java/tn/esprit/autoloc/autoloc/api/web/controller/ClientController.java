package tn.esprit.autoloc.autoloc.api.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.api.service.ClientService;
import tn.esprit.autoloc.autoloc.api.web.dto.*;
import java.util.List;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
@Tag(name="Client")
public class ClientController {
    private final ClientService service;

    @GetMapping
    public List<ClientResponse> lister() { return service.lister(); }

    @GetMapping("/{id}")
    public ClientResponse consulter(@PathVariable("id") Long id) { return service.consulter(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClientResponse ajouter(@Valid @RequestBody ClientRequest request) { return service.ajouter(request); }

    @PutMapping("/{id}")
    public ClientResponse modifier(@PathVariable("id") Long id, @Valid @RequestBody ClientRequest request) {
        return service.modifier(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable("id") Long id) { service.supprimer(id); }
}
