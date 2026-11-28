package tn.esprit.autoloc.autoloc.api.web.dto;

import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import tn.esprit.autoloc.autoloc.api.domain.*;

@Getter
@Setter
public class ReservationRequest {
    @NotNull
    private LocalDate dateDebut;

    @NotNull
    private LocalDate dateFin;

    @NotNull
    private StatutReservation statut;

    @NotNull @Positive
    private Long idClient;

    @NotNull @Positive
    private Long idVehicule;

    @Positive
    private Long idContrat;
    @AssertTrue(message = "dateFin doit etre posterieure ou egale a dateDebut")
    @com.fasterxml.jackson.annotation.JsonIgnore
    public boolean isPeriodeValide() {
        return dateDebut == null || dateFin == null || !dateFin.isBefore(dateDebut);
    }

}
