package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IMaintenanceRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;
import tn.esprit.autoloc.web.dto.MaintenanceDTO;
import tn.esprit.autoloc.web.dto.MaintenanceVehiculeAffectationDTO;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class MaintenanceServiceImpl implements IMaintenanceService {

    private final IMaintenanceRepository maintenanceRepository;
    private final IVehiculeRepository vehiculeRepository;

    private Maintenance toEntity(MaintenanceDTO dto) {
        Maintenance m = new Maintenance();
        m.setDateDebut(dto.getDateDebut());
        m.setDateFin(dto.getDateFin());
        m.setDescription(dto.getDescription());
        if (dto.getIdVehicule() != null) {
            Vehicule v = vehiculeRepository.findById(dto.getIdVehicule())
                    .orElseThrow(() -> new ResourceNotFoundException("Vehicule", dto.getIdVehicule()));
            m.setVehicule(v);
        }
        return m;
    }

    private MaintenanceDTO toDTO(Maintenance m) {
        MaintenanceDTO dto = new MaintenanceDTO();
        dto.setIdMaintenance(m.getIdMaintenance());
        dto.setDateDebut(m.getDateDebut());
        dto.setDateFin(m.getDateFin());
        dto.setDescription(m.getDescription());
        if (m.getVehicule() != null) {
            dto.setIdVehicule(m.getVehicule().getIdVehicule());
        }
        return dto;
    }

    @Override
    public MaintenanceDTO create(MaintenanceDTO dto) {
        if (dto.getIdMaintenance() != null) {
            throw new IllegalArgumentException("Une nouvelle maintenance ne doit pas avoir d'identifiant");
        }
        if (dto.getDateFin() != null && dto.getDateFin().isBefore(dto.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin ne peut pas être antérieure à la date de début");
        }
        return toDTO(maintenanceRepository.save(toEntity(dto)));
    }

    @Override
    public MaintenanceDTO findById(Long id) {
        return toDTO(maintenanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Maintenance", id)));
    }

    @Override
    public List<MaintenanceDTO> findAll() {
        return maintenanceRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public MaintenanceDTO update(Long id, MaintenanceDTO dto) {
        Maintenance existant = maintenanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Maintenance", id));
        if (dto.getDateFin() != null && dto.getDateFin().isBefore(dto.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin ne peut pas être antérieure à la date de début");
        }
        existant.setDateDebut(dto.getDateDebut());
        existant.setDateFin(dto.getDateFin());
        existant.setDescription(dto.getDescription());
        if (dto.getIdVehicule() != null) {
            Vehicule v = vehiculeRepository.findById(dto.getIdVehicule())
                    .orElseThrow(() -> new ResourceNotFoundException("Vehicule", dto.getIdVehicule()));
            existant.setVehicule(v);
        } else {
            existant.setVehicule(null);
        }
        return toDTO(maintenanceRepository.save(existant));
    }

    @Override
    public void deleteById(Long id) {
        if (!maintenanceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Maintenance", id);
        }
        maintenanceRepository.deleteById(id);
    }

    @Override
    public MaintenanceVehiculeAffectationDTO affecterVehicule(MaintenanceVehiculeAffectationDTO dto) {
        Maintenance maintenance = maintenanceRepository.findById(dto.getIdMaintenance())
                .orElseThrow(() -> new ResourceNotFoundException("Maintenance", dto.getIdMaintenance()));
        Vehicule vehicule = vehiculeRepository.findById(dto.getIdVehicule())
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", dto.getIdVehicule()));

        maintenance.setVehicule(vehicule);

        dto.setDescription(maintenance.getDescription());
        dto.setImmatriculationVehicule(vehicule.getImmatriculation());
        return dto;
    }

    @Override
    @Transactional(readOnly = true)
    public List<MaintenanceDTO> findMaintenancesByVehiculeId(Long idVehicule) {
        return maintenanceRepository.findByVehiculeIdVehicule(idVehicule)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<MaintenanceDTO> findMaintenancesByVehiculeIdJPQL(Long idVehicule) {
        return maintenanceRepository.findMaintenancesByVehiculeIdJPQL(idVehicule)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }
}