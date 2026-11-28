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
import tn.esprit.autoloc.autoloc.api.mapper.AgenceMapper;
import tn.esprit.autoloc.autoloc.api.web.dto.*;
import java.util.List;

@Service
@Validated
@RequiredArgsConstructor
@Transactional
public class AgenceService {
    private final AgenceRepository repository;
    private final AgenceMapper mapper;

    @Transactional(readOnly=true)
    public List<AgenceResponse> lister() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Transactional(readOnly=true)
    public AgenceResponse consulter(Long id) { return mapper.toResponse(trouver(id)); }

    public AgenceResponse ajouter(@Valid AgenceRequest request) {
        Agence entity = mapper.toEntity(request);
        return mapper.toResponse(repository.saveAndFlush(entity));
    }

    public AgenceResponse modifier(Long id, @Valid AgenceRequest request) {
        Agence entity = trouver(id);
        mapper.update(request, entity);
        repository.flush();
        return mapper.toResponse(entity);
    }

    public void supprimer(Long id) {
        Agence entity = trouver(id);
        if (!entity.getVehicules().isEmpty() || !entity.getEmployes().isEmpty()) conflitSuppression();
        repository.delete(entity);
        repository.flush();
    }

    private Agence trouver(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Agence introuvable : " + id));
    }


    private void conflitSuppression() {
        throw new ResponseStatusException(HttpStatus.CONFLICT,
                "Retirez ou reaffectez les associations avant la suppression");
    }
}
