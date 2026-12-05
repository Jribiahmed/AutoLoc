package tn.esprit.autoloc.autoloc.api.service;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import tn.esprit.autoloc.autoloc.api.mapper.ReservationMapper;
import tn.esprit.autoloc.autoloc.api.mapper.VehiculeMapper;

import tn.esprit.autoloc.autoloc.api.repository.AgenceRepository;
import tn.esprit.autoloc.autoloc.api.repository.ClientRepository;
import tn.esprit.autoloc.autoloc.api.repository.ReservationRepository;
import tn.esprit.autoloc.autoloc.api.repository.VehiculeRepository;

import tn.esprit.autoloc.autoloc.api.web.dto.AgenceVehiculeCountResponse;
import tn.esprit.autoloc.autoloc.api.web.dto.ClientReservationCountResponse;
import tn.esprit.autoloc.autoloc.api.web.dto.ReservationResponse;
import tn.esprit.autoloc.autoloc.api.web.dto.VehiculeResponse;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class JpqlService {

    private final VehiculeRepository vehiculeRepository;
    private final ReservationRepository reservationRepository;
    private final AgenceRepository agenceRepository;
    private final ClientRepository clientRepository;

    private final VehiculeMapper vehiculeMapper;
    private final ReservationMapper reservationMapper;

    // Exercice 1
    public List<VehiculeResponse> getVehiculesByAgence(
            Long idAgence
    ) {
        if (!agenceRepository.existsById(idAgence)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Agence introuvable : " + idAgence
            );
        }

        return vehiculeRepository
                .getVehiculesByAgence(idAgence)
                .stream()
                .map(vehiculeMapper::toResponse)
                .toList();
    }

    // Exercice 2
    public List<ReservationResponse> getReservationsByClient(
            Long idClient
    ) {
        if (!clientRepository.existsById(idClient)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Client introuvable : " + idClient
            );
        }

        return reservationRepository
                .getReservationsByClient(idClient)
                .stream()
                .map(reservationMapper::toResponse)
                .toList();
    }

    // Exercice 3
    public List<AgenceVehiculeCountResponse>
    countVehiculesByAgence() {

        return vehiculeRepository
                .countVehiculesByAgence()
                .stream()
                .map(ligne -> new AgenceVehiculeCountResponse(
                        (Long) ligne[0],
                        (String) ligne[1],
                        (Long) ligne[2]
                ))
                .toList();
    }

    // Exercice 4
    public List<ClientReservationCountResponse>
    countReservationsByClient() {

        return reservationRepository
                .countReservationsByClient()
                .stream()
                .map(ligne -> new ClientReservationCountResponse(
                        (Long) ligne[0],
                        (String) ligne[1],
                        (String) ligne[2],
                        (Long) ligne[3]
                ))
                .toList();
    }
}