package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.dto.MaintenanceDTO;
import tn.esprit.autoloc.web.dto.MaintenanceVehiculeAffectationDTO;

import java.util.List;

public interface IMaintenanceService {
    MaintenanceDTO create(MaintenanceDTO dto);
    MaintenanceDTO findById(Long id);
    List<MaintenanceDTO> findAll();
    MaintenanceDTO update(Long id, MaintenanceDTO dto);
    void deleteById(Long id);
    MaintenanceVehiculeAffectationDTO affecterVehicule(MaintenanceVehiculeAffectationDTO dto);

    List<MaintenanceDTO> findMaintenancesByVehiculeId(Long idVehicule);
    List<MaintenanceDTO> findMaintenancesByVehiculeIdJPQL(Long idVehicule);
}