package org.example.spring4ssa1.service;

import org.example.spring4ssa1.web.dto.VehiculeDTO;
import java.util.List;

public interface IVehiculeService {
    VehiculeDTO create(VehiculeDTO vehicule);
    VehiculeDTO findById(Long id);
    List<VehiculeDTO> findAll();
    VehiculeDTO update(Long id, VehiculeDTO vehicule);
    VehiculeDTO assignEquipment(Long vehiculeId, Long equipementId);
    List<VehiculeDTO> findByContratId(Long idContrat);
    List<VehiculeDTO> findByMaintenanceId(Long idMaintenance);

    void deleteById(Long id);
}
