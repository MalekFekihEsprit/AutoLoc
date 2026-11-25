package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import tn.esprit.autoloc.domain.StatutReservation;

import java.time.LocalDate;

@Data
public class ReservationDTO {

    private Long idReservation;

    @NotNull(message = "La date de début est obligatoire")
    private LocalDate dateDebut;

    @NotNull(message = "La date de fin est obligatoire")
    private LocalDate dateFin;

    @NotNull(message = "Le statut est obligatoire")
    private StatutReservation statut;

    @NotNull(message = "L'identifiant du client est obligatoire")
    private Long idClient;

    @NotNull(message = "L'identifiant du véhicule est obligatoire")
    private Long idVehicule;
}