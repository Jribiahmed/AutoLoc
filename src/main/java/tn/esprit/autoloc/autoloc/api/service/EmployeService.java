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
import tn.esprit.autoloc.autoloc.api.mapper.EmployeMapper;
import tn.esprit.autoloc.autoloc.api.web.dto.*;
import java.util.List;

@Service
@Validated
@RequiredArgsConstructor
@Transactional
public class EmployeService {
    private final EmployeRepository repository;
    private final EmployeMapper mapper;
    private final AgenceRepository agenceRepository;

    @Transactional(readOnly=true)
    public List<EmployeResponse> lister() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Transactional(readOnly=true)
    public EmployeResponse consulter(Long id) { return mapper.toResponse(trouver(id)); }

    public EmployeResponse ajouter(@Valid EmployeRequest request) {
        Employe entity = mapper.toEntity(request);
        associer(entity, request);
        return mapper.toResponse(repository.saveAndFlush(entity));
    }

    public EmployeResponse modifier(Long id, @Valid EmployeRequest request) {
        Employe entity = trouver(id);
        mapper.update(request, entity);
        associer(entity, request);
        repository.flush();
        return mapper.toResponse(entity);
    }

    public void supprimer(Long id) {
        Employe entity = trouver(id);
        
        repository.delete(entity);
        repository.flush();
    }

    private Employe trouver(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Employe introuvable : " + id));
    }

    private void associer(Employe entity, EmployeRequest request) {
        Long ancienId = entity.getAgence() == null ? null : entity.getAgence().getIdAgence();
        if (!java.util.Objects.equals(ancienId, request.getIdAgence())) {
            if (ancienId != null) {
                throw new ResponseStatusException(HttpStatus.CONFLICT,
                        "Utilisez la desaffectation avant de changer l'agence de l'employe");
            }
            entity.setAgence(request.getIdAgence() == null ? null : agenceRepository.findById(request.getIdAgence())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Agence introuvable")));
        }
    }

}
