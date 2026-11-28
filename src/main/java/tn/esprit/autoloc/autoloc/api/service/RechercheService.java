package tn.esprit.autoloc.autoloc.api.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import tn.esprit.autoloc.autoloc.api.domain.CategorieVehicule;
import tn.esprit.autoloc.autoloc.api.domain.StatutVehicule;
import tn.esprit.autoloc.autoloc.api.domain.Vehicule;

import tn.esprit.autoloc.autoloc.api.mapper.AgenceMapper;
import tn.esprit.autoloc.autoloc.api.mapper.MaintenanceMapper;
import tn.esprit.autoloc.autoloc.api.mapper.ReservationMapper;
import tn.esprit.autoloc.autoloc.api.mapper.VehiculeMapper;

import tn.esprit.autoloc.autoloc.api.repository.AgenceRepository;
import tn.esprit.autoloc.autoloc.api.repository.MaintenanceRepository;
import tn.esprit.autoloc.autoloc.api.repository.ReservationRepository;
import tn.esprit.autoloc.autoloc.api.repository.VehiculeRepository;

import tn.esprit.autoloc.autoloc.api.web.dto.AgenceResponse;
import tn.esprit.autoloc.autoloc.api.web.dto.MaintenanceResponse;
import tn.esprit.autoloc.autoloc.api.web.dto.ReservationResponse;
import tn.esprit.autoloc.autoloc.api.web.dto.VehiculeResponse;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class RechercheService {

    private final VehiculeRepository vehiculeRepository;
    private final AgenceRepository agenceRepository;
    private final ReservationRepository reservationRepository;
    private final MaintenanceRepository maintenanceRepository;

    private final VehiculeMapper vehiculeMapper;
    private final AgenceMapper agenceMapper;
    private final ReservationMapper reservationMapper;
    private final MaintenanceMapper maintenanceMapper;

    // 1
    public List<VehiculeResponse> parMarque(String marque) {
        return convertir(
                vehiculeRepository.findByMarque(marque)
        );
    }

    // 2
    public List<VehiculeResponse> parCategorie(
            CategorieVehicule categorie
    ) {
        return convertir(
                vehiculeRepository.findByCategorie(categorie)
        );
    }

    // 3
    public List<VehiculeResponse> disponibles() {
        return convertir(
                vehiculeRepository.findByStatut(
                        StatutVehicule.DISPONIBLE
                )
        );
    }

    // 4
    public List<AgenceResponse> agencesParVille(String ville) {
        return agenceRepository.findByVille(ville)
                .stream()
                .map(agenceMapper::toResponse)
                .toList();
    }

    // 5
    public List<VehiculeResponse> marqueContient(String texte) {
        return convertir(
                vehiculeRepository.findByMarqueContaining(texte)
        );
    }

    // 6
    public List<VehiculeResponse> modeleCommencePar(
            String prefixe
    ) {
        return convertir(
                vehiculeRepository.findByModeleStartingWith(prefixe)
        );
    }

    // 7
    public List<AgenceResponse> nomAgenceTerminePar(
            String suffixe
    ) {
        return agenceRepository.findByNomEndingWith(suffixe)
                .stream()
                .map(agenceMapper::toResponse)
                .toList();
    }

    // 8 : tarif > 100
    public List<VehiculeResponse> tarifSuperieur100() {
        return convertir(
                vehiculeRepository.findByTarifJournalierGreaterThan(
                        new BigDecimal("100")
                )
        );
    }

    // 9 : tarif < 50
    public List<VehiculeResponse> tarifInferieur50() {
        return convertir(
                vehiculeRepository.findByTarifJournalierLessThan(
                        new BigDecimal("50")
                )
        );
    }

    // 10 : tarif >= 80
    public List<VehiculeResponse> tarifSuperieurOuEgal80() {
        return convertir(
                vehiculeRepository
                        .findByTarifJournalierGreaterThanEqual(
                                new BigDecimal("80")
                        )
        );
    }

    // 11
    public List<VehiculeResponse> marqueDisponible(
            String marque
    ) {
        return convertir(
                vehiculeRepository.findByMarqueAndStatut(
                        marque,
                        StatutVehicule.DISPONIBLE
                )
        );
    }

    // 12
    public List<VehiculeResponse> suvOuBerline() {
        return convertir(
                vehiculeRepository.findByCategorieOrCategorie(
                        CategorieVehicule.SUV,
                        CategorieVehicule.BERLINE
                )
        );
    }

    // 13
    public List<VehiculeResponse> marqueTarifInferieur100(
            String marque
    ) {
        return convertir(
                vehiculeRepository
                        .findByMarqueAndTarifJournalierLessThan(
                                marque,
                                new BigDecimal("100")
                        )
        );
    }

    // 14
    public List<ReservationResponse> reservationsDebutApres(
            LocalDate date
    ) {
        return reservationRepository.findByDateDebutAfter(date)
                .stream()
                .map(reservationMapper::toResponse)
                .toList();
    }

    // 15
    public List<ReservationResponse> reservationsFinAvant(
            LocalDate date
    ) {
        return reservationRepository.findByDateFinBefore(date)
                .stream()
                .map(reservationMapper::toResponse)
                .toList();
    }

    // 16
    public List<MaintenanceResponse> maintenancesFinEntre(
            LocalDate debut,
            LocalDate fin
    ) {
        if (debut.isAfter(fin)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La date de debut doit preceder la date de fin"
            );
        }

        return maintenanceRepository
                .findByDateFinBetween(debut, fin)
                .stream()
                .map(maintenanceMapper::toResponse)
                .toList();
    }

    // 17
    public List<VehiculeResponse> disponiblesTarifCroissant() {
        return convertir(
                vehiculeRepository
                        .findByStatutOrderByTarifJournalierAsc(
                                StatutVehicule.DISPONIBLE
                        )
        );
    }

    // 18
    public List<VehiculeResponse> tarifDecroissant() {
        return convertir(
                vehiculeRepository
                        .findAllByOrderByTarifJournalierDesc()
        );
    }

    private List<VehiculeResponse> convertir(
            List<Vehicule> vehicules
    ) {
        return vehicules.stream()
                .map(vehiculeMapper::toResponse)
                .toList();
    }
}