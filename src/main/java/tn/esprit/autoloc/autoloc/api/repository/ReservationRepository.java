package tn.esprit.autoloc.autoloc.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.autoloc.api.domain.Reservation;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository
        extends JpaRepository<Reservation, Long> {

    // 14. Debut strictement apres une date
    List<Reservation> findByDateDebutAfter(LocalDate date);

    // 15. Fin strictement avant une date
    List<Reservation> findByDateFinBefore(LocalDate date);

    // Exercice 2 : reservations effectuees par un client
    @Query("""
        SELECT r
        FROM Reservation r
        WHERE r.client.idClient = :idClient
        ORDER BY r.idReservation
        """)
    List<Reservation> getReservationsByClient(
            @Param("idClient") Long idClient
    );


    // Exercice 4 : nombre de reservations par client
    @Query("""
        SELECT c.idClient, c.nom, c.prenom,
               COUNT(r.idReservation)
        FROM Client c
        LEFT JOIN c.reservations r
        GROUP BY c.idClient, c.nom, c.prenom
        ORDER BY c.idClient
        """)
    List<Object[]> countReservationsByClient();

}