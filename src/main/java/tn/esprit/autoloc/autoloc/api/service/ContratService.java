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
import tn.esprit.autoloc.autoloc.api.mapper.ContratMapper;
import tn.esprit.autoloc.autoloc.api.web.dto.*;
import java.util.List;

@Service
@Validated
@RequiredArgsConstructor
@Transactional
public class ContratService {
    private final ContratRepository repository;
    private final ContratMapper mapper;

    @Transactional(readOnly=true)
    public List<ContratResponse> lister() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Transactional(readOnly=true)
    public ContratResponse consulter(Long id) { return mapper.toResponse(trouver(id)); }

    public ContratResponse ajouter(@Valid ContratRequest request) {
        Contrat entity = mapper.toEntity(request);
        return mapper.toResponse(repository.saveAndFlush(entity));
    }

    public ContratResponse modifier(Long id, @Valid ContratRequest request) {
        Contrat entity = trouver(id);
        mapper.update(request, entity);
        repository.flush();
        return mapper.toResponse(entity);
    }

    public void supprimer(Long id) {
        Contrat entity = trouver(id);
        if (entity.getReservation() != null || !entity.getPaiements().isEmpty()) conflitSuppression();
        repository.delete(entity);
        repository.flush();
    }

    private Contrat trouver(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Contrat introuvable : " + id));
    }


    private void conflitSuppression() {
        throw new ResponseStatusException(HttpStatus.CONFLICT,
                "Retirez ou reaffectez les associations avant la suppression");
    }
}
