package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.IMaintenanceService;
import tn.esprit.autoloc.web.dto.MaintenanceDTO;
import tn.esprit.autoloc.web.dto.MaintenanceVehiculeAffectationDTO;

import java.util.List;

@RestController
@RequestMapping("/maintenances")
@RequiredArgsConstructor
@Tag(name = "Maintenances", description = "Gestion des maintenances")
public class MaintenanceController {

    private final IMaintenanceService maintenanceService;

    @GetMapping
    @Operation(summary = "Lister toutes les maintenances")
    public List<MaintenanceDTO> findAll() { return maintenanceService.findAll(); }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter une maintenance par son identifiant")
    public MaintenanceDTO findById(@PathVariable Long id) { return maintenanceService.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer une maintenance")
    public MaintenanceDTO create(@Valid @RequestBody MaintenanceDTO dto) { return maintenanceService.create(dto); }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier une maintenance")
    public MaintenanceDTO update(@PathVariable Long id, @Valid @RequestBody MaintenanceDTO dto) {
        return maintenanceService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer une maintenance")
    public void deleteById(@PathVariable Long id) { maintenanceService.deleteById(id); }

    @PutMapping("/affecter-vehicule")
    @Operation(summary = "Affecter une maintenance à un véhicule",
               description = "Associe la maintenance spécifiée au véhicule spécifié.")
    @ApiResponse(responseCode = "200", description = "Affectation réussie")
    public MaintenanceVehiculeAffectationDTO affecterVehicule(
            @Valid @RequestBody MaintenanceVehiculeAffectationDTO dto) {
        return maintenanceService.affecterVehicule(dto);
    }
    
    @GetMapping("/by-vehicule/{idVehicule}")
    @Operation(summary = "Lister les maintenances d'un véhicule")
    public List<MaintenanceDTO> findMaintenancesByVehiculeId(@PathVariable Long idVehicule) {
        return maintenanceService.findMaintenancesByVehiculeId(idVehicule);
    }

    @GetMapping("/by-vehicule-jpql/{idVehicule}")
    @Operation(summary = "Lister les maintenances par véhicule (Requête JPQL)")
    public List<MaintenanceDTO> findMaintenancesByVehiculeJPQL(@PathVariable Long idVehicule) {
        return maintenanceService.findMaintenancesByVehiculeIdJPQL(idVehicule);
    }
}