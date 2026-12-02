package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.web.dto.VehiculeDTO;
import tn.esprit.autoloc.web.dto.VehiculeEquipementAffectationDTO;

import java.util.List;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
@Tag(name = "Véhicules", description = "Gestion du parc automobile")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @GetMapping
    @Operation(summary = "Lister tous les véhicules")
    public List<VehiculeDTO> findAll() {
        return vehiculeService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un véhicule par son identifiant")
    public VehiculeDTO findById(@PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un véhicule")
    public VehiculeDTO create(@Valid @RequestBody VehiculeDTO dto) {
        return vehiculeService.create(dto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un véhicule")
    public VehiculeDTO update(@PathVariable Long id, @Valid @RequestBody VehiculeDTO dto) {
        return vehiculeService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un véhicule")
    public void deleteById(@PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    @PutMapping("/affecter-equipement")
    @Operation(summary = "Affecter un équipement à un véhicule",
               description = "Ajoute l'équipement spécifié à la collection d'équipements du véhicule.")
    @ApiResponse(responseCode = "200", description = "Équipement affecté avec succès")
    public VehiculeEquipementAffectationDTO affecterEquipement(
            @Valid @RequestBody VehiculeEquipementAffectationDTO dto) {
        return vehiculeService.affecterEquipement(dto);
    }

    @GetMapping("/by-contrat/{idContrat}")
    @Operation(summary = "Lister les véhicules d'un contrat",
            description = "Retourne le(s) véhicule(s) liés au contrat via sa réservation.")
    public List<VehiculeDTO> findVehiculesByContratId(@PathVariable Long idContrat) {
        return vehiculeService.findVehiculesByContratId(idContrat);
    }

    @GetMapping("/by-maintenance-sql/{idMaintenance}")
    @Operation(summary = "Lister les véhicules par maintenance (Requête SQL Native)")
    public List<VehiculeDTO> findVehiculesByMaintenanceSQL(@PathVariable Long idMaintenance) {
        return vehiculeService.findVehiculesByMaintenanceIdSQL(idMaintenance);
    }

    @GetMapping("/by-maintenance-jpql/{idMaintenance}")
    @Operation(summary = "Lister les véhicules par maintenance (Requête JPQL)")
    public List<VehiculeDTO> findVehiculesByMaintenanceJPQL(@PathVariable Long idMaintenance) {
        return vehiculeService.findVehiculesByMaintenanceIdJPQL(idMaintenance);
    }

    @GetMapping("/by-agence/{idAgence}")
    @Operation(summary = "Lister les véhicules d'une agence")
    public List<VehiculeDTO> findVehiculesByAgenceId(@PathVariable Long idAgence) {
        return vehiculeService.findVehiculesByAgenceId(idAgence);
    }
}