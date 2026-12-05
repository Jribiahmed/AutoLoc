package tn.esprit.autoloc.autoloc.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.autoloc.api.domain.CategorieVehicule;
import tn.esprit.autoloc.autoloc.api.domain.StatutVehicule;
import tn.esprit.autoloc.autoloc.api.domain.Vehicule;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface VehiculeRepository
        extends JpaRepository<Vehicule, Long> {

    // 1. Marque exacte
    List<Vehicule> findByMarque(String marque);

    // 2. Categorie exacte
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // 3. Statut exact
    List<Vehicule> findByStatut(StatutVehicule statut);

    // 5. Marque contenant une chaine
    List<Vehicule> findByMarqueContaining(String texte);

    // 6. Modele commencant par une chaine
    List<Vehicule> findByModeleStartingWith(String prefixe);

    // 8. Tarif strictement superieur
    List<Vehicule> findByTarifJournalierGreaterThan(
            BigDecimal tarif
    );

    // 9. Tarif strictement inferieur
    List<Vehicule> findByTarifJournalierLessThan(
            BigDecimal tarif
    );

    // 10. Tarif superieur ou egal
    List<Vehicule> findByTarifJournalierGreaterThanEqual(
            BigDecimal tarif
    );

    // 11. Marque ET statut
    List<Vehicule> findByMarqueAndStatut(
            String marque,
            StatutVehicule statut
    );

    // 12. Categorie 1 OU categorie 2
    List<Vehicule> findByCategorieOrCategorie(
            CategorieVehicule categorie1,
            CategorieVehicule categorie2
    );

    // 13. Marque ET tarif strictement inferieur
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(
            String marque,
            BigDecimal tarif
    );

    // 17. Statut avec tri par tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(
            StatutVehicule statut
    );

    // 18. Tous les vehicules par tarif decroissant
    List<Vehicule> findAllByOrderByTarifJournalierDesc();

    // Exercice 1 : vehicules appartenant a une agence
    @Query("""
        SELECT v
        FROM Vehicule v
        WHERE v.agence.idAgence = :idAgence
        ORDER BY v.idVehicule
        """)
    List<Vehicule> getVehiculesByAgence(
            @Param("idAgence") Long idAgence
    );


    // Exercice 3 : nombre de vehicules par agence
    @Query("""
        SELECT a.idAgence, a.nom, COUNT(v.idVehicule)
        FROM Agence a
        LEFT JOIN a.vehicules v
        GROUP BY a.idAgence, a.nom
        ORDER BY a.idAgence
        """)
    List<Object[]> countVehiculesByAgence();

}