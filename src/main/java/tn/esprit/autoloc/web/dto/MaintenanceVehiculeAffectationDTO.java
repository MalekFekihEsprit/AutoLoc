package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class MaintenanceVehiculeAffectationDTO {

    @NotNull(message = "L'identifiant de la maintenance est obligatoire")
    @Positive(message = "L'identifiant de la maintenance doit être positif")
    private Long idMaintenance;

    @NotNull(message = "L'identifiant du véhicule est obligatoire")
    @Positive(message = "L'identifiant du véhicule doit être positif")
    private Long idVehicule;

    // Champs de réponse enrichie
    private String description;
    private String immatriculationVehicule;
}