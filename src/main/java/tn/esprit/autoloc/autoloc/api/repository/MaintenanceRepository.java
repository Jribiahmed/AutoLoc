package tn.esprit.autoloc.autoloc.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.autoloc.api.domain.Maintenance;

import java.time.LocalDate;
import java.util.List;

public interface MaintenanceRepository
        extends JpaRepository<Maintenance, Long> {

    // 16. Date de fin comprise entre deux dates
    List<Maintenance> findByDateFinBetween(
            LocalDate debut,
            LocalDate fin
    );
}