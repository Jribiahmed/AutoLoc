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
import tn.esprit.autoloc.autoloc.api.mapper.EquipementMapper;
import tn.esprit.autoloc.autoloc.api.web.dto.*;
import java.util.List;

@Service
@Validated
@RequiredArgsConstructor
@Transactional
public class EquipementService {
    private final EquipementRepository repository;
    private final EquipementMapper mapper;

    @Transactional(readOnly=true)
    public List<EquipementResponse> lister() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Transactional(readOnly=true)
    public EquipementResponse consulter(Long id) { return mapper.toResponse(trouver(id)); }

    public EquipementResponse ajouter(@Valid EquipementRequest request) {
        Equipement entity = mapper.toEntity(request);
        return mapper.toResponse(repository.saveAndFlush(entity));
    }

    public EquipementResponse modifier(Long id, @Valid EquipementRequest request) {
        Equipement entity = trouver(id);
        mapper.update(request, entity);
        repository.flush();
        return mapper.toResponse(entity);
    }

    public void supprimer(Long id) {
        Equipement entity = trouver(id);
        if (!entity.getVehicules().isEmpty()) conflitSuppression();
        repository.delete(entity);
        repository.flush();
    }

    private Equipement trouver(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Equipement introuvable : " + id));
    }


    private void conflitSuppression() {
        throw new ResponseStatusException(HttpStatus.CONFLICT,
                "Retirez ou reaffectez les associations avant la suppression");
    }
}
