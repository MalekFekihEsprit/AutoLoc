package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.IReservationService;
import tn.esprit.autoloc.web.dto.ReservationDTO;

import java.util.List;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
@Tag(name = "Réservations", description = "Gestion des réservations")
public class ReservationController {

    private final IReservationService reservationService;

    @GetMapping
    @Operation(summary = "Lister toutes les réservations")
    public List<ReservationDTO> findAll() { return reservationService.findAll(); }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter une réservation par son identifiant")
    public ReservationDTO findById(@PathVariable Long id) { return reservationService.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer une réservation")
    public ReservationDTO create(@Valid @RequestBody ReservationDTO dto) { return reservationService.create(dto); }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier une réservation")
    public ReservationDTO update(@PathVariable Long id, @Valid @RequestBody ReservationDTO dto) {
        return reservationService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer une réservation")
    public void deleteById(@PathVariable Long id) { reservationService.deleteById(id); }
    
    @GetMapping("/by-client/{idClient}")
    @Operation(summary = "Lister les réservations d'un client")
    public List<ReservationDTO> findReservationsByClientId(@PathVariable Long idClient) {
        return reservationService.findReservationsByClientId(idClient);
    }

    @GetMapping("/by-vehicule/{idVehicule}")
    @Operation(summary = "Lister les réservations d'un véhicule")
    public List<ReservationDTO> findReservationsByVehiculeId(@PathVariable Long idVehicule) {
        return reservationService.findReservationsByVehiculeId(idVehicule);
    }
}