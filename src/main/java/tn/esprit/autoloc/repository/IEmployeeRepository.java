package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Employee;

import java.util.List;

public interface IEmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByAgenceIdAgence(Long idAgence);
}