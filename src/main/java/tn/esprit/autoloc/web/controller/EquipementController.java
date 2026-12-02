package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.IEquipementService;
import tn.esprit.autoloc.web.dto.EquipementDTO;

import java.util.List;

@RestController
@RequestMapping("/equipements")
@RequiredArgsConstructor
@Tag(name = "Équipements", description = "Gestion des équipements")
public class EquipementController {

    private final IEquipementService equipementService;

    @GetMapping
    @Operation(summary = "Lister tous les équipements")
    public List<EquipementDTO> findAll() { return equipementService.findAll(); }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un équipement par son identifiant")
    public EquipementDTO findById(@PathVariable Long id) { return equipementService.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un équipement")
    public EquipementDTO create(@Valid @RequestBody EquipementDTO dto) { return equipementService.create(dto); }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un équipement")
    public EquipementDTO update(@PathVariable Long id, @Valid @RequestBody EquipementDTO dto) {
        return equipementService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un équipement")
    public void deleteById(@PathVariable Long id) { equipementService.deleteById(id); }

    @GetMapping("/by-vehicule/{idVehicule}")
    @Operation(summary = "Lister les équipements d'un véhicule")
    public List<EquipementDTO> findEquipementsByVehiculeId(@PathVariable Long idVehicule) {
        return equipementService.findEquipementsByVehiculeId(idVehicule);
    }
}