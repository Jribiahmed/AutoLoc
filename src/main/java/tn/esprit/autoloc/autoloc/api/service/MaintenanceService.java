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
import tn.esprit.autoloc.autoloc.api.mapper.MaintenanceMapper;
import tn.esprit.autoloc.autoloc.api.web.dto.*;
import java.util.List;

@Service
@Validated
@RequiredArgsConstructor
@Transactional
public class MaintenanceService {
    private final MaintenanceRepository repository;
    private final MaintenanceMapper mapper;
    private final VehiculeRepository vehiculeRepository;

    @Transactional(readOnly=true)
    public List<MaintenanceResponse> lister() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Transactional(readOnly=true)
    public MaintenanceResponse consulter(Long id) { return mapper.toResponse(trouver(id)); }

    public MaintenanceResponse ajouter(@Valid MaintenanceRequest request) {
        Maintenance entity = mapper.toEntity(request);
        associer(entity, request);
        return mapper.toResponse(repository.saveAndFlush(entity));
    }

    public MaintenanceResponse modifier(Long id, @Valid MaintenanceRequest request) {
        Maintenance entity = trouver(id);
        mapper.update(request, entity);
        associer(entity, request);
        repository.flush();
        return mapper.toResponse(entity);
    }

    public void supprimer(Long id) {
        Maintenance entity = trouver(id);
        
        repository.delete(entity);
        repository.flush();
    }

    private Maintenance trouver(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Maintenance introuvable : " + id));
    }

    private void associer(Maintenance entity, MaintenanceRequest request) {
        entity.setVehicule(request.getIdVehicule() == null ? null : vehiculeRepository.findById(request.getIdVehicule())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vehicule introuvable")));
    }

}
