package tn.esprit.autoloc.autoloc.api.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autoloc.autoloc.api.domain.*;
import tn.esprit.autoloc.autoloc.api.repository.*;
import tn.esprit.autoloc.autoloc.api.mapper.ReservationMapper;
import tn.esprit.autoloc.autoloc.api.web.dto.*;
import java.util.List;

@Service
@Validated
@RequiredArgsConstructor
@Transactional
public class ReservationService {
    private final ReservationRepository repository;
    private final ReservationMapper mapper;
    private final ClientRepository clientRepository;
    private final VehiculeRepository vehiculeRepository;
    private final ContratRepository contratRepository;

    @Transactional(readOnly=true)
    public List<ReservationResponse> lister() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Transactional(readOnly=true)
    public ReservationResponse consulter(Long id) { return mapper.toResponse(trouver(id)); }

    public ReservationResponse ajouter(@Valid ReservationRequest request) {
        Reservation entity = mapper.toEntity(request);
        associer(entity, request);
        return mapper.toResponse(repository.saveAndFlush(entity));
    }

    public ReservationResponse modifier(Long id, @Valid ReservationRequest request) {
        Reservation entity = trouver(id);
        mapper.update(request, entity);
        associer(entity, request);
        repository.flush();
        return mapper.toResponse(entity);
    }

    public void supprimer(Long id) {
        Reservation entity = trouver(id);
        
        repository.delete(entity);
        repository.flush();
    }

    private Reservation trouver(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Reservation introuvable : " + id));
    }

    private void associer(Reservation entity, ReservationRequest request) {
        entity.setClient(request.getIdClient() == null ? null : clientRepository.findById(request.getIdClient())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Client introuvable")));
        entity.setVehicule(request.getIdVehicule() == null ? null : vehiculeRepository.findById(request.getIdVehicule())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vehicule introuvable")));
        if (entity.getContrat() != null && request.getIdContrat() != null
                && !entity.getContrat().getIdContrat().equals(request.getIdContrat())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Dissociez d'abord le contrat actuel");
        }
        Contrat contrat = request.getIdContrat() == null ? null : contratRepository.findById(request.getIdContrat())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Contrat introuvable"));
        if (contrat != null && contrat.getReservation() != null
                && !java.util.Objects.equals(contrat.getReservation().getIdReservation(), entity.getIdReservation())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Contrat deja associe a une reservation");
        }
        if (entity.getContrat() != null) entity.getContrat().setReservation(null);
        entity.setContrat(contrat);
        if (contrat != null) contrat.setReservation(entity);
    }

}
