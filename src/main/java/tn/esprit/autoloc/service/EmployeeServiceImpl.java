package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employee;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IEmployeeRepository;
import tn.esprit.autoloc.web.dto.EmployeeDTO;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeeServiceImpl implements IEmployeeService {

    private final IEmployeeRepository employeeRepository;
    private final IAgenceRepository agenceRepository;

    private Employee toEntity(EmployeeDTO dto) {
        Employee e = new Employee();
        e.setNom(dto.getNom());
        e.setPrenom(dto.getPrenom());
        e.setRole(dto.getRole());
        if (dto.getIdAgence() != null) {
            Agence a = agenceRepository.findById(dto.getIdAgence())
                    .orElseThrow(() -> new ResourceNotFoundException("Agence", dto.getIdAgence()));
            e.setAgence(a);
        }
        return e;
    }

    private EmployeeDTO toDTO(Employee e) {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setIdEmployee(e.getIdEmployee());
        dto.setNom(e.getNom());
        dto.setPrenom(e.getPrenom());
        dto.setRole(e.getRole());
        if (e.getAgence() != null) {
            dto.setIdAgence(e.getAgence().getIdAgence());
        }
        return dto;
    }

    @Override
    public EmployeeDTO create(EmployeeDTO dto) {
        if (dto.getIdEmployee() != null) {
            throw new IllegalArgumentException("Un nouvel employé ne doit pas avoir d'identifiant");
        }
        return toDTO(employeeRepository.save(toEntity(dto)));
    }

    @Override
    public EmployeeDTO findById(Long id) {
        return toDTO(employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", id)));
    }

    @Override
    public List<EmployeeDTO> findAll() {
        return employeeRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public EmployeeDTO update(Long id, EmployeeDTO dto) {
        Employee existant = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", id));
        existant.setNom(dto.getNom());
        existant.setPrenom(dto.getPrenom());
        existant.setRole(dto.getRole());
        if (dto.getIdAgence() != null) {
            Agence a = agenceRepository.findById(dto.getIdAgence())
                    .orElseThrow(() -> new ResourceNotFoundException("Agence", dto.getIdAgence()));
            existant.setAgence(a);
        } else {
            existant.setAgence(null);
        }
        return toDTO(employeeRepository.save(existant));
    }

    @Override
    public void deleteById(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Employee", id);
        }
        employeeRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeDTO> findEmployeesByAgenceId(Long idAgence) {
        return employeeRepository.findByAgenceIdAgence(idAgence)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }
}