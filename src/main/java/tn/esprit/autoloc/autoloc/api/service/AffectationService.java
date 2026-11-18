package tn.esprit.autoloc.autoloc.api.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autoloc.autoloc.api.domain.Agence;
import tn.esprit.autoloc.autoloc.api.domain.Employe;
import tn.esprit.autoloc.autoloc.api.domain.Equipement;
import tn.esprit.autoloc.autoloc.api.domain.Vehicule;
import tn.esprit.autoloc.autoloc.api.repository.AgenceRepository;
import tn.esprit.autoloc.autoloc.api.repository.EmployeRepository;
import tn.esprit.autoloc.autoloc.api.repository.EquipementRepository;
import tn.esprit.autoloc.autoloc.api.repository.VehiculeRepository;

@Service
@RequiredArgsConstructor
@Transactional
public class AffectationService {

    private final EmployeRepository employeRepository;
    private final AgenceRepository agenceRepository;
    private final VehiculeRepository vehiculeRepository;
    private final EquipementRepository equipementRepository;

    public Employe desaffecterEmploye(Long idEmploye) {
        Employe employe = trouverEmploye(idEmploye);
        Agence ancienneAgence = employe.getAgence();

        if (ancienneAgence != null) {
            ancienneAgence.getEmployes().remove(employe);
            employe.setAgence(null);
        }

        return employe;
    }

    public Employe affecterEmploye(Long idEmploye, Long idAgence) {
        Employe employe = trouverEmploye(idEmploye);
        Agence agence = trouverAgence(idAgence);

        if (employe.getAgence() != null) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Désaffectez d'abord cet employé de son agence actuelle"
            );
        }

        employe.setAgence(agence);
        agence.getEmployes().add(employe);

        return employe;
    }

    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule vehicule = trouverVehicule(idVehicule);
        Agence agence = trouverAgence(idAgence);
        Agence ancienneAgence = vehicule.getAgence();

        if (ancienneAgence != null
                && ancienneAgence.getIdAgence().equals(idAgence)) {
            return vehicule;
        }

        if (ancienneAgence != null) {
            ancienneAgence.getVehicules().remove(vehicule);
        }

        vehicule.setAgence(agence);
        agence.getVehicules().add(vehicule);

        return vehicule;
    }

    public Vehicule affecterEquipement(
            Long idVehicule,
            Long idEquipement
    ) {
        Vehicule vehicule = trouverVehicule(idVehicule);
        Equipement equipement = trouverEquipement(idEquipement);

        vehicule.getEquipements().add(equipement);
        equipement.getVehicules().add(vehicule);

        return vehicule;
    }

    public Vehicule desaffecterEquipement(
            Long idVehicule,
            Long idEquipement
    ) {
        Vehicule vehicule = trouverVehicule(idVehicule);
        Equipement equipement = trouverEquipement(idEquipement);

        vehicule.getEquipements().remove(equipement);
        equipement.getVehicules().remove(vehicule);

        return vehicule;
    }

    private Employe trouverEmploye(Long id) {
        return employeRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Employé introuvable : " + id
                ));
    }

    private Agence trouverAgence(Long id) {
        return agenceRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Agence introuvable : " + id
                ));
    }

    private Vehicule trouverVehicule(Long id) {
        return vehiculeRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Véhicule introuvable : " + id
                ));
    }

    private Equipement trouverEquipement(Long id) {
        return equipementRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Équipement introuvable : " + id
                ));
    }
}