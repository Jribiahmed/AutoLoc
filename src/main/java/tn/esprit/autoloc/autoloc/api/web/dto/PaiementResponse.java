package tn.esprit.autoloc.autoloc.api.web.dto;

import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import tn.esprit.autoloc.autoloc.api.domain.*;

@Getter
@Setter
public class PaiementResponse {
    private Long idPaiement;

    private BigDecimal montant;

    private LocalDate datePaiement;

    private ModePaiement modePaiement;

    private Long idContrat;
}
