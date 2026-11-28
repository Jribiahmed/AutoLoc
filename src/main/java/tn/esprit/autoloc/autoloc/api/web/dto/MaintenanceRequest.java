package tn.esprit.autoloc.autoloc.api.web.dto;

import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import tn.esprit.autoloc.autoloc.api.domain.*;

@Getter
@Setter
public class MaintenanceRequest {
    @NotNull
    private LocalDate dateDebut;

    private LocalDate dateFin;

    @Size(max=255)
    private String description;

    @NotNull @Positive
    private Long idVehicule;
    @AssertTrue(message = "dateFin doit etre posterieure ou egale a dateDebut")
    @com.fasterxml.jackson.annotation.JsonIgnore
    public boolean isPeriodeValide() {
        return dateDebut == null || dateFin == null || !dateFin.isBefore(dateDebut);
    }

}
