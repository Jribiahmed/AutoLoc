package tn.esprit.autoloc.autoloc.api.web.dto;

import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import tn.esprit.autoloc.autoloc.api.domain.*;

@Getter
@Setter
public class VehiculeRequest {
    @NotBlank @Size(max=20)
    private String immatriculation;

    @NotBlank @Size(max=50)
    private String marque;

    @NotBlank @Size(max=50)
    private String modele;

    @NotNull
    private CategorieVehicule categorie;

    @NotNull @DecimalMin(value="0", inclusive=false) @Digits(integer=8, fraction=2)
    private BigDecimal tarifJournalier;

    @NotNull
    private StatutVehicule statut;

    @NotNull @Positive
    private Long idAgence;
}
