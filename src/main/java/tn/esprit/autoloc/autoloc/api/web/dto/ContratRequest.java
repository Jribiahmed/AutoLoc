package tn.esprit.autoloc.autoloc.api.web.dto;

import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import tn.esprit.autoloc.autoloc.api.domain.*;

@Getter
@Setter
public class ContratRequest {
    @NotNull
    private LocalDate dateSignature;

    @NotNull @DecimalMin("0") @Digits(integer=8, fraction=2)
    private BigDecimal montantTotal;

    private boolean valide;
}
