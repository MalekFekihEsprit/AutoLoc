package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Maintenance;

import java.util.List;

public interface IMaintenanceRepository extends JpaRepository<Maintenance, Long> {
    
    List<Maintenance> findByVehiculeIdVehicule(Long idVehicule);

    @Query("SELECT m FROM Maintenance m WHERE m.vehicule.idVehicule = :idVehicule")
    List<Maintenance> findMaintenancesByVehiculeIdJPQL(@Param("idVehicule") Long idVehicule);
}