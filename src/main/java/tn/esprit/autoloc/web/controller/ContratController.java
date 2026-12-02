package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.IContratService;
import tn.esprit.autoloc.web.dto.ContratDTO;

import java.util.List;

@RestController
@RequestMapping("/contrats")
@RequiredArgsConstructor
@Tag(name = "Contrats", description = "Gestion des contrats de location")
public class ContratController {

    private final IContratService contratService;

    @GetMapping
    @Operation(summary = "Lister tous les contrats")
    public List<ContratDTO> findAll() { return contratService.findAll(); }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un contrat par son identifiant")
    public ContratDTO findById(@PathVariable Long id) { return contratService.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un contrat",
               description = "Crée un contrat et ses paiements associés s'ils sont fournis dans le corps.")
    public ContratDTO create(@Valid @RequestBody ContratDTO dto) { return contratService.create(dto); }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un contrat")
    public ContratDTO update(@PathVariable Long id, @Valid @RequestBody ContratDTO dto) {
        return contratService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un contrat",
               description = "Supprime le contrat et ses paiements via la cascade REMOVE.")
    public void deleteById(@PathVariable Long id) { contratService.deleteById(id); }

    @GetMapping("/by-vehicule/{idVehicule}")
    @Operation(summary = "Lister les contrats d'un véhicule",
            description = "Retourne les contrats liés aux réservations de ce véhicule.")
    public List<ContratDTO> findContratsByVehiculeId(@PathVariable Long idVehicule) {
        return contratService.findContratsByVehiculeId(idVehicule);
    }

    @GetMapping("/by-reservation/{idReservation}")
    @Operation(summary = "Lister le(s) contrat(s) d'une réservation")
    public List<ContratDTO> findContratsByReservationId(@PathVariable Long idReservation) {
        return contratService.findContratsByReservationId(idReservation);
    }
}