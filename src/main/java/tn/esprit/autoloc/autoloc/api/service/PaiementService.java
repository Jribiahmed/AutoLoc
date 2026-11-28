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
import tn.esprit.autoloc.autoloc.api.mapper.PaiementMapper;
import tn.esprit.autoloc.autoloc.api.web.dto.*;
import java.util.List;

@Service
@Validated
@RequiredArgsConstructor
@Transactional
public class PaiementService {
    private final PaiementRepository repository;
    private final PaiementMapper mapper;
    private final ContratRepository contratRepository;

    @Transactional(readOnly=true)
    public List<PaiementResponse> lister() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Transactional(readOnly=true)
    public PaiementResponse consulter(Long id) { return mapper.toResponse(trouver(id)); }

    public PaiementResponse ajouter(@Valid PaiementRequest request) {
        Paiement entity = mapper.toEntity(request);
        associer(entity, request);
        return mapper.toResponse(repository.saveAndFlush(entity));
    }

    public PaiementResponse modifier(Long id, @Valid PaiementRequest request) {
        Paiement entity = trouver(id);
        mapper.update(request, entity);
        associer(entity, request);
        repository.flush();
        return mapper.toResponse(entity);
    }

    public void supprimer(Long id) {
        Paiement entity = trouver(id);
        
        repository.delete(entity);
        repository.flush();
    }

    private Paiement trouver(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Paiement introuvable : " + id));
    }

    private void associer(Paiement entity, PaiementRequest request) {
        Contrat cible = contratRepository.findById(request.getIdContrat())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Contrat introuvable"));
        if (entity.getContrat() != null && !entity.getContrat().getIdContrat().equals(cible.getIdContrat())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Un paiement existant ne peut pas changer de contrat");
        }
        entity.setContrat(cible);
    }

}
