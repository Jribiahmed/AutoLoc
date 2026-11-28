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
import tn.esprit.autoloc.autoloc.api.repository.*;
import tn.esprit.autoloc.autoloc.api.domain.*;

@Service
@RequiredArgsConstructor
@Transactional
public class AffectationService {

    private final EmployeRepository employeRepository;
    private final AgenceRepository agenceRepository;
    private final VehiculeRepository vehiculeRepository;
    private final EquipementRepository equipementRepository;

    private final ReservationRepository reservationRepository;
    private final ClientRepository clientRepository;
    private final ContratRepository contratRepository;
    private final MaintenanceRepository maintenanceRepository;
    private final PaiementRepository paiementRepository;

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

    public Reservation affecterClient(Long id, Long cibleId) {
        Reservation entity = reservationRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Reservation introuvable"));
        Client cible = clientRepository.findById(cibleId).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Client introuvable"));
        entity.setClient(cible);
        return entity;
    }

    public Reservation affecterVehiculeReservation(Long id, Long cibleId) {
        Reservation entity = reservationRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Reservation introuvable"));
        Vehicule cible = vehiculeRepository.findById(cibleId).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Vehicule introuvable"));
        entity.setVehicule(cible);
        return entity;
    }

    public Maintenance affecterVehiculeMaintenance(Long id, Long cibleId) {
        Maintenance entity = maintenanceRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Maintenance introuvable"));
        Vehicule cible = vehiculeRepository.findById(cibleId).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Vehicule introuvable"));
        entity.setVehicule(cible);
        return entity;
    }

    public Reservation affecterContrat(Long idReservation, Long idContrat) {
        Reservation reservation = reservationRepository.findById(idReservation).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Reservation introuvable"));
        Contrat contrat = contratRepository.findById(idContrat).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Contrat introuvable"));
        if (reservation.getContrat() != null && !reservation.getContrat().getIdContrat().equals(idContrat)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Dissociez d'abord le contrat actuel");
        }
        if (contrat.getReservation() != null && !contrat.getReservation().getIdReservation().equals(idReservation)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Contrat deja associe");
        }
        reservation.setContrat(contrat);
        contrat.setReservation(reservation);
        return reservation;
    }

    public Reservation desaffecterContrat(Long idReservation) {
        Reservation reservation = reservationRepository.findById(idReservation).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Reservation introuvable"));
        if (reservation.getContrat() != null) reservation.getContrat().setReservation(null);
        reservation.setContrat(null);
        return reservation;
    }

    public Paiement affecterPaiement(Long idPaiement, Long idContrat) {
        Paiement paiement = paiementRepository.findById(idPaiement).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Paiement introuvable"));
        Contrat contrat = contratRepository.findById(idContrat).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Contrat introuvable"));
        if (paiement.getContrat() != null && !paiement.getContrat().getIdContrat().equals(idContrat)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Un paiement existant ne peut pas changer de contrat (orphanRemoval)");
        }
        paiement.setContrat(contrat);
        return paiement;
    }
}
