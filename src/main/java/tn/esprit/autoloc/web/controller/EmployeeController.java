package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.IEmployeeService;
import tn.esprit.autoloc.web.dto.EmployeeDTO;

import java.util.List;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
@Tag(name = "Employés", description = "Gestion des employés")
public class EmployeeController {

    private final IEmployeeService employeeService;

    @GetMapping
    @Operation(summary = "Lister tous les employés")
    public List<EmployeeDTO> findAll() { return employeeService.findAll(); }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un employé par son identifiant")
    public EmployeeDTO findById(@PathVariable Long id) { return employeeService.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un employé")
    public EmployeeDTO create(@Valid @RequestBody EmployeeDTO dto) { return employeeService.create(dto); }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un employé")
    public EmployeeDTO update(@PathVariable Long id, @Valid @RequestBody EmployeeDTO dto) {
        return employeeService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un employé")
    public void deleteById(@PathVariable Long id) { employeeService.deleteById(id); }

    @GetMapping("/by-agence/{idAgence}")
    @Operation(summary = "Lister les employés d'une agence")
    public List<EmployeeDTO> findEmployeesByAgenceId(@PathVariable Long idAgence) {
        return employeeService.findEmployeesByAgenceId(idAgence);
    }
}