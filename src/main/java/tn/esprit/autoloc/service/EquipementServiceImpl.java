package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.web.dto.EquipementDTO;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class EquipementServiceImpl implements IEquipementService {

    private final IEquipementRepository equipementRepository;

    private Equipement toEntity(EquipementDTO dto) {
        Equipement e = new Equipement();
        e.setLibelle(dto.getLibelle());
        return e;
    }

    private EquipementDTO toDTO(Equipement e) {
        EquipementDTO dto = new EquipementDTO();
        dto.setIdEquipement(e.getIdEquipement());
        dto.setLibelle(e.getLibelle());
        return dto;
    }

    @Override
    public EquipementDTO create(EquipementDTO dto) {
        if (dto.getIdEquipement() != null) {
            throw new IllegalArgumentException("Un nouvel équipement ne doit pas avoir d'identifiant");
        }
        return toDTO(equipementRepository.save(toEntity(dto)));
    }

    @Override
    public EquipementDTO findById(Long id) {
        return toDTO(equipementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", id)));
    }

    @Override
    public List<EquipementDTO> findAll() {
        return equipementRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public EquipementDTO update(Long id, EquipementDTO dto) {
        Equipement existant = equipementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", id));
        existant.setLibelle(dto.getLibelle());
        return toDTO(equipementRepository.save(existant));
    }

    @Override
    public void deleteById(Long id) {
        if (!equipementRepository.existsById(id)) {
            throw new ResourceNotFoundException("Equipement", id);
        }
        equipementRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EquipementDTO> findEquipementsByVehiculeId(Long idVehicule) {
        return equipementRepository.findByVehiculesIdVehicule(idVehicule)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }
}