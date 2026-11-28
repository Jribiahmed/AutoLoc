package tn.esprit.autoloc.autoloc.api.web.dto;

import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import tn.esprit.autoloc.autoloc.api.domain.*;

@Getter
@Setter
public class ClientRequest {
    @NotBlank @Size(max=50)
    private String nom;

    @NotBlank @Size(max=50)
    private String prenom;

    @NotBlank @Email @Size(max=100)
    private String email;

    @NotBlank @Size(max=20)
    private String telephone;

    @NotBlank @Size(max=30)
    private String numPermis;

    @NotNull
    private LocalDate dateInscription;
}
