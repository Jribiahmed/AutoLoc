package tn.esprit.autoloc.autoloc.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.autoloc.api.domain.Agence;

import java.util.List;

public interface AgenceRepository
        extends JpaRepository<Agence, Long> {

    // 4. Agences d'une ville
    List<Agence> findByVille(String ville);

    // 7. Nom se terminant par une chaine
    List<Agence> findByNomEndingWith(String suffixe);
}