package tn.esprit.autoloc.autoloc.api;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autoloc.autoloc.api.domain.*;
import tn.esprit.autoloc.autoloc.api.mapper.*;
import tn.esprit.autoloc.autoloc.api.repository.*;
import tn.esprit.autoloc.autoloc.api.service.AffectationService;
import tn.esprit.autoloc.autoloc.api.web.dto.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AssociationsDtoTest {
    final EmployeRepository employes = mock(EmployeRepository.class);
    final AgenceRepository agences = mock(AgenceRepository.class);
    final VehiculeRepository vehicules = mock(VehiculeRepository.class);
    final EquipementRepository equipements = mock(EquipementRepository.class);
    final ReservationRepository reservations = mock(ReservationRepository.class);
    final ClientRepository clients = mock(ClientRepository.class);
    final ContratRepository contrats = mock(ContratRepository.class);
    final MaintenanceRepository maintenances = mock(MaintenanceRepository.class);
    final PaiementRepository paiements = mock(PaiementRepository.class);
    final AffectationService service = new AffectationService(employes, agences, vehicules,
            equipements, reservations, clients, contrats, maintenances, paiements);

    @Test void employeDoitEtreDesaffecteAvantTransfert() {
        Employe employe = new Employe(); employe.setIdEmploye(1L);
        Agence ancienne = new Agence(); ancienne.setIdAgence(2L);
        Agence nouvelle = new Agence(); nouvelle.setIdAgence(3L);
        employe.setAgence(ancienne); ancienne.getEmployes().add(employe);
        when(employes.findById(1L)).thenReturn(Optional.of(employe));
        when(agences.findById(3L)).thenReturn(Optional.of(nouvelle));
        assertEquals(HttpStatus.CONFLICT,
                assertThrows(ResponseStatusException.class, () -> service.affecterEmploye(1L, 3L)).getStatusCode());
        service.desaffecterEmploye(1L);
        assertNull(employe.getAgence()); assertTrue(ancienne.getEmployes().isEmpty());
        service.affecterEmploye(1L, 3L);
        assertSame(nouvelle, employe.getAgence()); assertTrue(nouvelle.getEmployes().contains(employe));
    }

    @Test void equipementAjoutIdempotentEtRetraitSansSuppression() {
        Vehicule vehicule = new Vehicule(); Equipement equipement = new Equipement();
        when(vehicules.findById(1L)).thenReturn(Optional.of(vehicule));
        when(equipements.findById(2L)).thenReturn(Optional.of(equipement));
        service.affecterEquipement(1L, 2L); service.affecterEquipement(1L, 2L);
        assertEquals(1, vehicule.getEquipements().size()); assertEquals(1, equipement.getVehicules().size());
        service.desaffecterEquipement(1L, 2L);
        assertTrue(vehicule.getEquipements().isEmpty()); assertTrue(equipement.getVehicules().isEmpty());
        verify(equipements, never()).delete(any()); verify(vehicules, never()).delete(any());
    }

    @Test void contratNePeutAppartenirADeuxReservations() {
        Contrat contrat = new Contrat(); contrat.setIdContrat(1L);
        Reservation premiere = new Reservation(); premiere.setIdReservation(2L);
        Reservation seconde = new Reservation(); seconde.setIdReservation(3L);
        contrat.setReservation(premiere); premiere.setContrat(contrat);
        when(contrats.findById(1L)).thenReturn(Optional.of(contrat));
        when(reservations.findById(3L)).thenReturn(Optional.of(seconde));
        when(reservations.findById(2L)).thenReturn(Optional.of(premiere));
        assertEquals(HttpStatus.CONFLICT,
                assertThrows(ResponseStatusException.class, () -> service.affecterContrat(3L, 1L)).getStatusCode());
        service.desaffecterContrat(2L);
        assertNull(contrat.getReservation()); assertNull(premiere.getContrat());
        service.affecterContrat(3L, 1L);
        assertSame(contrat, seconde.getContrat()); assertSame(seconde, contrat.getReservation());
    }

    @Test void paiementNeChangePasDeContratPourEviterOrphanRemoval() {
        Contrat ancien = new Contrat(); ancien.setIdContrat(1L);
        Contrat nouveau = new Contrat(); nouveau.setIdContrat(2L);
        Paiement paiement = new Paiement(); paiement.setContrat(ancien);
        when(paiements.findById(3L)).thenReturn(Optional.of(paiement));
        when(contrats.findById(2L)).thenReturn(Optional.of(nouveau));
        assertEquals(HttpStatus.CONFLICT,
                assertThrows(ResponseStatusException.class, () -> service.affecterPaiement(3L, 2L)).getStatusCode());
        assertSame(ancien, paiement.getContrat());
    }

    @Test void identifiantAbsentRetourne404() {
        when(employes.findById(99L)).thenReturn(Optional.empty());
        assertEquals(HttpStatus.NOT_FOUND,
                assertThrows(ResponseStatusException.class, () -> service.desaffecterEmploye(99L)).getStatusCode());
    }

    @Test void mapperVehiculeAplatitLesRelationsEtPreserveLesAssociationsALaMiseAJour() {
        VehiculeMapper mapper = Mappers.getMapper(VehiculeMapper.class);
        Vehicule vehicule = new Vehicule(); vehicule.setIdVehicule(1L);
        Agence agence = new Agence(); agence.setIdAgence(2L); vehicule.setAgence(agence);
        Equipement equipement = new Equipement(); equipement.setIdEquipement(3L);
        vehicule.getEquipements().add(equipement);
        VehiculeResponse response = mapper.toResponse(vehicule);
        assertEquals(2L, response.getIdAgence()); assertEquals(java.util.List.of(3L), response.getIdsEquipements());
        VehiculeRequest request = new VehiculeRequest(); request.setMarque("Renault"); request.setIdAgence(55L);
        mapper.update(request, vehicule);
        assertEquals(1L, vehicule.getIdVehicule()); assertSame(agence, vehicule.getAgence());
        assertTrue(vehicule.getEquipements().contains(equipement)); assertEquals("Renault", vehicule.getMarque());
        Vehicule nouvelle = mapper.toEntity(request);
        assertNull(nouvelle.getIdVehicule()); assertNull(nouvelle.getAgence());
    }

    @Test void neufMappersGeneresEtRelationsNullGerees() {
        assertNotNull(Mappers.getMapper(AgenceMapper.class).toResponse(new Agence()));
        assertNotNull(Mappers.getMapper(ClientMapper.class).toResponse(new Client()));
        assertNull(Mappers.getMapper(EmployeMapper.class).toResponse(new Employe()).getIdAgence());
        assertNotNull(Mappers.getMapper(EquipementMapper.class).toResponse(new Equipement()));
        assertNull(Mappers.getMapper(ReservationMapper.class).toResponse(new Reservation()).getIdContrat());
        assertNull(Mappers.getMapper(ContratMapper.class).toResponse(new Contrat()).getIdReservation());
        assertNull(Mappers.getMapper(PaiementMapper.class).toResponse(new Paiement()).getIdContrat());
        assertNull(Mappers.getMapper(MaintenanceMapper.class).toResponse(new Maintenance()).getIdVehicule());
        assertNull(Mappers.getMapper(VehiculeMapper.class).toResponse(new Vehicule()).getIdAgence());
    }

    @Test void validationDatesEtTarif() {
        try (var factory = jakarta.validation.Validation.buildDefaultValidatorFactory()) {
            var validator = factory.getValidator();
            ReservationRequest reservation = new ReservationRequest();
            reservation.setDateDebut(LocalDate.of(2026, 12, 3)); reservation.setDateFin(LocalDate.of(2026, 12, 1));
            reservation.setStatut(StatutReservation.EN_ATTENTE); reservation.setIdClient(1L); reservation.setIdVehicule(2L);
            assertTrue(validator.validate(reservation).stream().anyMatch(v -> v.getPropertyPath().toString().equals("periodeValide")));
            VehiculeRequest vehicule = new VehiculeRequest(); vehicule.setTarifJournalier(BigDecimal.ZERO);
            assertTrue(validator.validate(vehicule).stream().anyMatch(v -> v.getPropertyPath().toString().equals("tarifJournalier")));
        }
    }
}
