package tn.esprit.autoloc.autoloc.api.web.dto;

import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import tn.esprit.autoloc.autoloc.api.domain.*;

@Getter
@Setter
public class EmployeResponse {
    private Long idEmploye;

    private String nom;

    private String prenom;

    private RoleEmploye role;

    private Long idAgence;
}
