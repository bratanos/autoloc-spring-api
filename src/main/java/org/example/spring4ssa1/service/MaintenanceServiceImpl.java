package org.example.spring4ssa1.service;

import lombok.RequiredArgsConstructor;
import org.example.spring4ssa1.domain.Maintenance;
import org.example.spring4ssa1.domain.Vehicule;
import org.example.spring4ssa1.exception.ResourceNotFoundException;
import org.example.spring4ssa1.repository.MaintenanceRepository;
import org.example.spring4ssa1.repository.VehiculeRepository;
import org.example.spring4ssa1.web.Mapper.AppMapper;
import org.example.spring4ssa1.web.dto.MaintenanceDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MaintenanceServiceImpl implements IMaintenanceService {

    private final MaintenanceRepository repository;
    private final VehiculeRepository vehiculeRepository;
    private final AppMapper mapper;

    @Override
    public MaintenanceDTO create(MaintenanceDTO maintenanceDto) {
        Maintenance maintenance = mapper.toMaintenanceEntity(maintenanceDto);
        if (maintenance.getIdMaintenance() != null) {
            throw new IllegalArgumentException("La nouvelle maintenance ne doit pas contenir d'identifiant");
        }
        validateMaintenance(maintenance);
        return mapper.toMaintenanceDto(repository.save(maintenance));
    }

    @Override
    public MaintenanceDTO findById(Long id) {
        return mapper.toMaintenanceDto(getByIdOrThrow(id));
    }

    @Override
    public List<MaintenanceDTO> findAll() {
        return repository.findAll().stream().map(mapper::toMaintenanceDto).toList();
    }

    @Override
    public MaintenanceDTO update(Long id, MaintenanceDTO maintenanceDto) {
        Maintenance existing = getByIdOrThrow(id);
        Maintenance maintenance = mapper.toMaintenanceEntity(maintenanceDto);
        validateMaintenance(maintenance);
        existing.setVehicule(maintenance.getVehicule());
        existing.setDateDebut(maintenance.getDateDebut());
        existing.setDateFin(maintenance.getDateFin());
        existing.setDescription(maintenance.getDescription());
        return mapper.toMaintenanceDto(repository.save(existing));
    }

    @Override
    public MaintenanceDTO assignToVehicle(Long maintenanceId, Long vehiculeId) {
        Maintenance maintenance = getByIdOrThrow(maintenanceId);
        Vehicule vehicule = vehiculeRepository.findById(vehiculeId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", vehiculeId));

        maintenance.setVehicule(vehicule);
        return mapper.toMaintenanceDto(repository.save(maintenance));
    }

    @Override
    public List<MaintenanceDTO> findByVehiculeId(Long vehiculeId) {
        return repository.findByVehiculeIdVehicule(vehiculeId)
                .stream()
                .map(mapper::toMaintenanceDto)
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Maintenance", id);
        }
        repository.deleteById(id);
    }

    private void validateMaintenance(Maintenance maintenance) {
        if (maintenance.getDateDebut() != null && maintenance.getDateFin() != null
                && maintenance.getDateFin().isBefore(maintenance.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin ne peut pas etre anterieure a la date de debut");
        }
    }

    private Maintenance getByIdOrThrow(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Maintenance", id));
    }
}