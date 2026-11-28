package tn.esprit.autoloc.autoloc.api.web.dto;

import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import tn.esprit.autoloc.autoloc.api.domain.*;

@Getter
@Setter
public class VehiculeResponse {
    private Long idVehicule;

    private String immatriculation;

    private String marque;

    private String modele;

    private CategorieVehicule categorie;

    private BigDecimal tarifJournalier;

    private StatutVehicule statut;

    private Long idAgence;

    private java.util.List<Long> idsEquipements;

    private java.util.List<Long> idsMaintenances;
}
