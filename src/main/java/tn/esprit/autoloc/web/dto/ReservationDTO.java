package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tn.esprit.autoloc.domain.StatutReservation;

import java.time.LocalDate;

/** DTO de l'entité Reservation (sans véhicule, client ni contrat). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDTO {

    private Long idReservation;

    @NotNull(message = "La date de début est obligatoire")
    private LocalDate dateDebut;

    @NotNull(message = "La date de fin est obligatoire")
    private LocalDate dateFin;

    @NotNull(message = "La date de réservation est obligatoire")
    private LocalDate dateReservation;

    @NotNull(message = "Le statut est obligatoire")
    private StatutReservation statut;
}
