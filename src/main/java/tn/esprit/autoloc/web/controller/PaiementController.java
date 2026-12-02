package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.IPaiementService;
import tn.esprit.autoloc.web.dto.PaiementDTO;

import java.util.List;

@RestController
@RequestMapping("/paiements")
@RequiredArgsConstructor
@Tag(name = "Paiements", description = "Consultation des paiements (lecture seule — création via le Contrat)")
public class PaiementController {

    private final IPaiementService paiementService;

    @GetMapping
    @Operation(summary = "Lister tous les paiements")
    public List<PaiementDTO> findAll() { return paiementService.findAll(); }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un paiement par son identifiant")
    public PaiementDTO findById(@PathVariable Long id) { return paiementService.findById(id); }

    @GetMapping("/by-contrat/{idContrat}")
    @Operation(summary = "Lister les paiements d'un contrat")
    public List<PaiementDTO> findPaiementsByContratId(@PathVariable Long idContrat) {
        return paiementService.findPaiementsByContratId(idContrat);
    }
}