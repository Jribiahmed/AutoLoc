package tn.esprit.autoloc.autoloc.api.web.dto;

import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import tn.esprit.autoloc.autoloc.api.domain.*;

@Getter
@Setter
public class AgenceRequest {
    @NotBlank @Size(max=100)
    private String nom;

    @NotBlank @Size(max=50)
    private String ville;

    @NotBlank @Size(max=150)
    private String adresse;

    @NotBlank @Size(max=20)
    private String telephone;
}
