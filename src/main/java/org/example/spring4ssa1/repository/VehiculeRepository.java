package org.example.spring4ssa1.repository;

import org.example.spring4ssa1.domain.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    List<Vehicule> findByReservationsContratIdContrat(Long idContrat);

    @Query("SELECT m.vehicule FROM Maintenance m WHERE m.idMaintenance = :idMaintenance")
    List<Vehicule> findVehiculesByMaintenanceId(@Param("idMaintenance") Long idMaintenance);
}
