package tn.esprit.autoloc.autoloc.api.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autoloc.autoloc.api.domain.Vehicule;
import tn.esprit.autoloc.autoloc.api.repository.AgenceRepository;
import tn.esprit.autoloc.autoloc.api.repository.VehiculeRepository;
import tn.esprit.autoloc.autoloc.api.service.validation.VehiculeValidator;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class VehiculeService {

    private final VehiculeRepository repository;
    private final AgenceRepository agenceRepository;
    private final VehiculeValidator validator;

    @Transactional(readOnly = true)
    public List<Vehicule> lister() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Vehicule consulter(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Véhicule introuvable : " + id
                ));
    }

    public Vehicule ajouter(Vehicule vehicule) {
        validerTarif(vehicule);
        vehicule.setIdVehicule(null);
        rattacherAgence(vehicule);
        return repository.save(vehicule);
    }

    public Vehicule modifier(Long id, Vehicule donnees) {
        Vehicule existant = consulter(id);
        validerTarif(donnees);

        if (donnees.getAgence() != null) {
            rattacherAgence(donnees);
            existant.setAgence(donnees.getAgence());
        }

        existant.setImmatriculation(donnees.getImmatriculation());
        existant.setMarque(donnees.getMarque());
        existant.setModele(donnees.getModele());
        existant.setCategorie(donnees.getCategorie());
        existant.setTarifJournalier(donnees.getTarifJournalier());
        existant.setStatut(donnees.getStatut());

        return repository.save(existant);
    }

    public void supprimer(Long id) {
        repository.delete(consulter(id));
    }

    private void validerTarif(Vehicule vehicule) {
        try {
            validator.valider(vehicule);
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, ex.getMessage(), ex
            );
        }
    }

    private void rattacherAgence(Vehicule vehicule) {
        if (vehicule.getAgence() == null
                || vehicule.getAgence().getIdAgence() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Une agence est obligatoire"
            );
        }

        Long idAgence = vehicule.getAgence().getIdAgence();
        vehicule.setAgence(agenceRepository.findById(idAgence).orElseThrow(() ->
                new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Agence introuvable : " + idAgence
                )));
    }
}