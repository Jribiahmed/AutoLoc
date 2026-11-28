package tn.esprit.autoloc.autoloc.api.web.dto;

import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import tn.esprit.autoloc.autoloc.api.domain.*;

@Getter
@Setter
public class EmployeRequest {
    @NotBlank @Size(max=50)
    private String nom;

    @NotBlank @Size(max=50)
    private String prenom;

    @NotNull
    private RoleEmploye role;

    @Positive
    private Long idAgence;
}
