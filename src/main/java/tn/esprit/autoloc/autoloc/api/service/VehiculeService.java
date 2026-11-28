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
import tn.esprit.autoloc.autoloc.api.mapper.VehiculeMapper;
import tn.esprit.autoloc.autoloc.api.web.dto.*;
import java.util.List;

@Service
@Validated
@RequiredArgsConstructor
@Transactional
public class VehiculeService {
    private final VehiculeRepository repository;
    private final VehiculeMapper mapper;
    private final AgenceRepository agenceRepository;
    private final tn.esprit.autoloc.autoloc.api.service.validation.VehiculeValidator validator;

    @Transactional(readOnly=true)
    public List<VehiculeResponse> lister() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Transactional(readOnly=true)
    public VehiculeResponse consulter(Long id) { return mapper.toResponse(trouver(id)); }

    public VehiculeResponse ajouter(@Valid VehiculeRequest request) {
        Vehicule entity = mapper.toEntity(request);
        associer(entity, request);
        return mapper.toResponse(repository.saveAndFlush(entity));
    }

    public VehiculeResponse modifier(Long id, @Valid VehiculeRequest request) {
        Vehicule entity = trouver(id);
        mapper.update(request, entity);
        associer(entity, request);
        repository.flush();
        return mapper.toResponse(entity);
    }

    public void supprimer(Long id) {
        Vehicule entity = trouver(id);
        if (!entity.getEquipements().isEmpty() || !entity.getMaintenances().isEmpty()) conflitSuppression();
        repository.delete(entity);
        repository.flush();
    }

    private Vehicule trouver(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Vehicule introuvable : " + id));
    }

    private void associer(Vehicule entity, VehiculeRequest request) {
        entity.setAgence(request.getIdAgence() == null ? null : agenceRepository.findById(request.getIdAgence())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Agence introuvable")));
        try { validator.valider(entity); }
        catch (IllegalArgumentException ex) { throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage(), ex); }
    }

    private void conflitSuppression() {
        throw new ResponseStatusException(HttpStatus.CONFLICT,
                "Retirez ou reaffectez les associations avant la suppression");
    }
}
