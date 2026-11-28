package tn.esprit.autoloc.autoloc.api.web.dto;

import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import tn.esprit.autoloc.autoloc.api.domain.*;

@Getter
@Setter
public class AgenceResponse {
    private Long idAgence;

    private String nom;

    private String ville;

    private String adresse;

    private String telephone;

    private java.util.List<Long> idsVehicules;

    private java.util.List<Long> idsEmployes;
}
