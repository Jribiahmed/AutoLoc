package tn.esprit.autoloc.autoloc.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.autoloc.api.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository
        extends JpaRepository<Reservation, Long> {

    // 14. Debut strictement apres une date
    List<Reservation> findByDateDebutAfter(LocalDate date);

    // 15. Fin strictement avant une date
    List<Reservation> findByDateFinBefore(LocalDate date);
}