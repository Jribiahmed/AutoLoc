package tn.esprit.autoloc.autoloc.api.service.validation;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.autoloc.api.domain.Vehicule;

@Component
public class VehiculeValidator {

    public void valider(Vehicule vehicule) {
        if (vehicule == null) {
            throw new IllegalArgumentException("Le véhicule est obligatoire");
        }

        if (vehicule.getTarifJournalier() == null
                || vehicule.getTarifJournalier().signum() <= 0) {
            throw new IllegalArgumentException(
                    "Le tarif journalier doit être strictement positif"
            );
        }
    }
}