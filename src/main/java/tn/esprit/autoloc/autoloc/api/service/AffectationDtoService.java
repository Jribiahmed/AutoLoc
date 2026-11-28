package tn.esprit.autoloc.autoloc.api.service;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autoloc.api.mapper.*;
import tn.esprit.autoloc.autoloc.api.web.dto.*;

@Service
@RequiredArgsConstructor
@Transactional
public class AffectationDtoService {
    private final AffectationService service;
    private final EmployeMapper employeMapper;
    private final MaintenanceMapper maintenanceMapper;
    private final PaiementMapper paiementMapper;
    private final ReservationMapper reservationMapper;
    private final VehiculeMapper vehiculeMapper;

    public EmployeResponse desaffecterEmploye(Long id) {
        return employeMapper.toResponse(service.desaffecterEmploye(id));
    }

    public EmployeResponse affecterEmploye(Long id, Long cibleId) {
        return employeMapper.toResponse(service.affecterEmploye(id, cibleId));
    }

    public VehiculeResponse affecterVehicule(Long id, Long cibleId) {
        return vehiculeMapper.toResponse(service.affecterVehicule(id, cibleId));
    }

    public VehiculeResponse affecterEquipement(Long id, Long cibleId) {
        return vehiculeMapper.toResponse(service.affecterEquipement(id, cibleId));
    }

    public VehiculeResponse desaffecterEquipement(Long id, Long cibleId) {
        return vehiculeMapper.toResponse(service.desaffecterEquipement(id, cibleId));
    }

    public ReservationResponse affecterClient(Long id, Long cibleId) {
        return reservationMapper.toResponse(service.affecterClient(id, cibleId));
    }

    public ReservationResponse affecterVehiculeReservation(Long id, Long cibleId) {
        return reservationMapper.toResponse(service.affecterVehiculeReservation(id, cibleId));
    }

    public ReservationResponse affecterContrat(Long id, Long cibleId) {
        return reservationMapper.toResponse(service.affecterContrat(id, cibleId));
    }

    public ReservationResponse desaffecterContrat(Long id) {
        return reservationMapper.toResponse(service.desaffecterContrat(id));
    }

    public MaintenanceResponse affecterVehiculeMaintenance(Long id, Long cibleId) {
        return maintenanceMapper.toResponse(service.affecterVehiculeMaintenance(id, cibleId));
    }

    public PaiementResponse affecterPaiement(Long id, Long cibleId) {
        return paiementMapper.toResponse(service.affecterPaiement(id, cibleId));
    }
}
