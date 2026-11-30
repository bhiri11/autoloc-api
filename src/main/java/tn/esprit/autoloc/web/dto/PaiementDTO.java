package tn.esprit.autoloc.web.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tn.esprit.autoloc.domain.ModePaiement;
import tn.esprit.autoloc.domain.StatutPaiement;

import java.math.BigDecimal;
import java.time.LocalDate;

/** DTO de l'entité Paiement (consultation uniquement, donc sans contraintes de saisie). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaiementDTO {

    private Long idPaiement;
    private BigDecimal montant;
    private LocalDate datePaiement;
    private ModePaiement modePaiement;
    private StatutPaiement statut;
}
