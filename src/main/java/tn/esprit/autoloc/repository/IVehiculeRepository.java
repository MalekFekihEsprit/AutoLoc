package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
    
    List<Vehicule> findByAgenceIdAgence(Long idAgence);

    @Query(value = "SELECT v.* FROM vehicule v JOIN maintenance m ON m.vehicule_id_vehicule = v.id_vehicule WHERE m.id_maintenance = :idMaintenance", nativeQuery = true)
    List<Vehicule> findVehiculesByMaintenanceIdSQL(@Param("idMaintenance") Long idMaintenance);

    @Query("SELECT v FROM Vehicule v JOIN Maintenance m ON m.vehicule = v WHERE m.idMaintenance = :idMaintenance")
    List<Vehicule> findVehiculesByMaintenanceIdJPQL(@Param("idMaintenance") Long idMaintenance);
}