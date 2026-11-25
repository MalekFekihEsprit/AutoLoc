package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class VehiculeEquipementAffectationDTO {

    @NotNull(message = "L'identifiant du véhicule est obligatoire")
    @Positive(message = "L'identifiant du véhicule doit être positif")
    private Long idVehicule;

    @NotNull(message = "L'identifiant de l'équipement est obligatoire")
    @Positive(message = "L'identifiant de l'équipement doit être positif")
    private Long idEquipement;

    // Champs de réponse enrichie
    private String immatriculation;
    private String libelleEquipement;
}