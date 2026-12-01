package org.example.spring4ssa1.service;

import org.example.spring4ssa1.web.dto.MaintenanceDTO;
import java.util.List;

public interface IMaintenanceService {
    MaintenanceDTO create(MaintenanceDTO maintenance);
    MaintenanceDTO findById(Long id);
    List<MaintenanceDTO> findAll();
    MaintenanceDTO update(Long id, MaintenanceDTO maintenance);
    MaintenanceDTO assignToVehicle(Long maintenanceId, Long vehiculeId);
    List<MaintenanceDTO> findByVehiculeId(Long vehiculeId);
    void deleteById(Long id);
}
