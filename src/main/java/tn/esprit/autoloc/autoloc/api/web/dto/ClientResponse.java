package tn.esprit.autoloc.autoloc.api.web.dto;

import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import tn.esprit.autoloc.autoloc.api.domain.*;

@Getter
@Setter
public class ClientResponse {
    private Long idClient;

    private String nom;

    private String prenom;

    private String email;

    private String telephone;

    private String numPermis;

    private LocalDate dateInscription;

    private java.util.List<Long> idsReservations;
}
