package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.dto.VehiculeDTO;
import tn.esprit.autoloc.web.dto.VehiculeEquipementAffectationDTO;

import java.util.List;

public interface IVehiculeService {
    VehiculeDTO create(VehiculeDTO dto);
    VehiculeDTO findById(Long id);
    List<VehiculeDTO> findAll();
    VehiculeDTO update(Long id, VehiculeDTO dto);
    void deleteById(Long id);
    VehiculeEquipementAffectationDTO affecterEquipement(VehiculeEquipementAffectationDTO dto);

    List<VehiculeDTO> findVehiculesByContratId(Long idContrat);

    List<VehiculeDTO> findVehiculesByMaintenanceIdSQL(Long idMaintenance);
    List<VehiculeDTO> findVehiculesByMaintenanceIdJPQL(Long idMaintenance);

    List<VehiculeDTO> findVehiculesByAgenceId(Long idAgence);
}