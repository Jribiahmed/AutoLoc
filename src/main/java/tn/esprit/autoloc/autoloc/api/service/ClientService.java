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
import tn.esprit.autoloc.autoloc.api.mapper.ClientMapper;
import tn.esprit.autoloc.autoloc.api.web.dto.*;
import java.util.List;

@Service
@Validated
@RequiredArgsConstructor
@Transactional
public class ClientService {
    private final ClientRepository repository;
    private final ClientMapper mapper;

    @Transactional(readOnly=true)
    public List<ClientResponse> lister() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Transactional(readOnly=true)
    public ClientResponse consulter(Long id) { return mapper.toResponse(trouver(id)); }

    public ClientResponse ajouter(@Valid ClientRequest request) {
        Client entity = mapper.toEntity(request);
        return mapper.toResponse(repository.saveAndFlush(entity));
    }

    public ClientResponse modifier(Long id, @Valid ClientRequest request) {
        Client entity = trouver(id);
        mapper.update(request, entity);
        repository.flush();
        return mapper.toResponse(entity);
    }

    public void supprimer(Long id) {
        Client entity = trouver(id);
        if (!entity.getReservations().isEmpty()) conflitSuppression();
        repository.delete(entity);
        repository.flush();
    }

    private Client trouver(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Client introuvable : " + id));
    }


    private void conflitSuppression() {
        throw new ResponseStatusException(HttpStatus.CONFLICT,
                "Retirez ou reaffectez les associations avant la suppression");
    }
}
