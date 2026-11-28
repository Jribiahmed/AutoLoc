package tn.esprit.autoloc.autoloc.api.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autoloc.api.service.ReservationService;
import tn.esprit.autoloc.autoloc.api.web.dto.*;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
@Tag(name="Reservation")
public class ReservationController {
    private final ReservationService service;

    @GetMapping
    public List<ReservationResponse> lister() { return service.lister(); }

    @GetMapping("/{id}")
    public ReservationResponse consulter(@PathVariable("id") Long id) { return service.consulter(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReservationResponse ajouter(@Valid @RequestBody ReservationRequest request) { return service.ajouter(request); }

    @PutMapping("/{id}")
    public ReservationResponse modifier(@PathVariable("id") Long id, @Valid @RequestBody ReservationRequest request) {
        return service.modifier(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable("id") Long id) { service.supprimer(id); }
}
