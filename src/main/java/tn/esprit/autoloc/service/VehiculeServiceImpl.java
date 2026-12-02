package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IContratRepository;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;
import tn.esprit.autoloc.web.dto.VehiculeDTO;
import tn.esprit.autoloc.web.dto.VehiculeEquipementAffectationDTO;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class VehiculeServiceImpl implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;
    private final IContratRepository contratRepository;

    private Vehicule toEntity(VehiculeDTO dto) {
        Vehicule v = new Vehicule();
        v.setImmatriculation(dto.getImmatriculation());
        v.setMarque(dto.getMarque());
        v.setModele(dto.getModele());
        v.setCategorie(dto.getCategorie());
        v.setTarifJournalier(dto.getTarifJournalier());
        v.setStatut(dto.getStatut());
        if (dto.getIdAgence() != null) {
            Agence agence = agenceRepository.findById(dto.getIdAgence())
                    .orElseThrow(() -> new ResourceNotFoundException("Agence", dto.getIdAgence()));
            v.setAgence(agence);
        }
        return v;
    }

    private VehiculeDTO toDTO(Vehicule v) {
        VehiculeDTO dto = new VehiculeDTO();
        dto.setIdVehicule(v.getIdVehicule());
        dto.setImmatriculation(v.getImmatriculation());
        dto.setMarque(v.getMarque());
        dto.setModele(v.getModele());
        dto.setCategorie(v.getCategorie());
        dto.setTarifJournalier(v.getTarifJournalier());
        dto.setStatut(v.getStatut());
        if (v.getAgence() != null) {
            dto.setIdAgence(v.getAgence().getIdAgence());
        }
        return dto;
    }

    @Override
    public VehiculeDTO create(VehiculeDTO dto) {
        if (dto.getIdVehicule() != null) {
            throw new IllegalArgumentException("Un nouveau véhicule ne doit pas avoir d'identifiant");
        }
        return toDTO(vehiculeRepository.save(toEntity(dto)));
    }

    @Override
    public VehiculeDTO findById(Long id) {
        return toDTO(vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id)));
    }

    @Override
    public List<VehiculeDTO> findAll() {
        return vehiculeRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public VehiculeDTO update(Long id, VehiculeDTO dto) {
        Vehicule existant = vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
        existant.setImmatriculation(dto.getImmatriculation());
        existant.setMarque(dto.getMarque());
        existant.setModele(dto.getModele());
        existant.setCategorie(dto.getCategorie());
        existant.setTarifJournalier(dto.getTarifJournalier());
        existant.setStatut(dto.getStatut());
        if (dto.getIdAgence() != null) {
            Agence agence = agenceRepository.findById(dto.getIdAgence())
                    .orElseThrow(() -> new ResourceNotFoundException("Agence", dto.getIdAgence()));
            existant.setAgence(agence);
        } else {
            existant.setAgence(null);
        }
        return toDTO(vehiculeRepository.save(existant));
    }

    @Override
    public void deleteById(Long id) {
        if (!vehiculeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Vehicule", id);
        }
        vehiculeRepository.deleteById(id);
    }

    @Override
    public VehiculeEquipementAffectationDTO affecterEquipement(VehiculeEquipementAffectationDTO dto) {
        Vehicule vehicule = vehiculeRepository.findById(dto.getIdVehicule())
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", dto.getIdVehicule()));
        Equipement equipement = equipementRepository.findById(dto.getIdEquipement())
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", dto.getIdEquipement()));

        vehicule.getEquipements().add(equipement);

        dto.setImmatriculation(vehicule.getImmatriculation());
        dto.setLibelleEquipement(equipement.getLibelle());
        return dto;
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findVehiculesByContratId(Long idContrat) {
        Contrat contrat = contratRepository.findById(idContrat)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", idContrat));
        if (contrat.getReservation() == null || contrat.getReservation().getVehicule() == null) {
            return List.of();
        }
        return List.of(toDTO(contrat.getReservation().getVehicule()));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findVehiculesByAgenceId(Long idAgence) {
        return vehiculeRepository.findByAgenceIdAgence(idAgence)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findVehiculesByMaintenanceIdSQL(Long idMaintenance) {
        return vehiculeRepository.findVehiculesByMaintenanceIdSQL(idMaintenance)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findVehiculesByMaintenanceIdJPQL(Long idMaintenance) {
        return vehiculeRepository.findVehiculesByMaintenanceIdJPQL(idMaintenance)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }
}