package tn.esprit.autoloc.autoloc.api.web.dto;

import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import tn.esprit.autoloc.autoloc.api.domain.*;

@Getter
@Setter
public class MaintenanceResponse {
    private Long idMaintenance;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    private String description;

    private Long idVehicule;
}
