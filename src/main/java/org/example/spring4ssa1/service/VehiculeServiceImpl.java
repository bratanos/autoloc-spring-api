package org.example.spring4ssa1.service;

import lombok.RequiredArgsConstructor;
import org.example.spring4ssa1.domain.Equipement;
import org.example.spring4ssa1.domain.Vehicule;
import org.example.spring4ssa1.exception.ResourceNotFoundException;
import org.example.spring4ssa1.repository.EquipementRepository;
import org.example.spring4ssa1.repository.VehiculeRepository;
import org.example.spring4ssa1.web.Mapper.AppMapper;
import org.example.spring4ssa1.web.dto.VehiculeDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class VehiculeServiceImpl implements IVehiculeService {

    private final VehiculeRepository repository;
    private final EquipementRepository equipementRepository;
    private final AppMapper mapper;

    @Override
    public VehiculeDTO create(VehiculeDTO vehiculeDto) {
        Vehicule vehicule = mapper.toVehiculeEntity(vehiculeDto);
        if (vehicule.getIdVehicule() != null) {
            throw new IllegalArgumentException("Le nouveau véhicule ne doit pas contenir d'identifiant");
        }
        validateVehicule(vehicule);
        return mapper.toVehiculeDto(repository.save(vehicule));
    }

    @Override
    public VehiculeDTO findById(Long id) {
        return mapper.toVehiculeDto(getByIdOrThrow(id));
    }

    @Override
    public List<VehiculeDTO> findAll() {
        return repository.findAll().stream().map(mapper::toVehiculeDto).toList();
    }

    @Override
    public VehiculeDTO update(Long id, VehiculeDTO vehiculeDto) {
        Vehicule existing = getByIdOrThrow(id);
        Vehicule vehicule = mapper.toVehiculeEntity(vehiculeDto);
        validateVehicule(vehicule);
        // Copier les champs modifiables (scalars et agence). Ne pas remplacer les collections (equipements, reservations).
        existing.setImmatriculation(vehicule.getImmatriculation());
        existing.setMarque(vehicule.getMarque());
        existing.setModele(vehicule.getModele());
        existing.setCategorie(vehicule.getCategorie());
        existing.setTarifJournalier(vehicule.getTarifJournalier());
        existing.setStatut(vehicule.getStatut());
        existing.setAgence(vehicule.getAgence());
        return mapper.toVehiculeDto(repository.save(existing));
    }

    @Override
    public VehiculeDTO assignEquipment(Long vehiculeId, Long equipementId) {
        Vehicule vehicule = getByIdOrThrow(vehiculeId);
        Equipement equipement = equipementRepository.findById(equipementId)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", equipementId));

        vehicule.getEquipements().add(equipement);
        equipement.getVehicules().add(vehicule);
        return mapper.toVehiculeDto(repository.save(vehicule));
    }

    @Override
    public List<VehiculeDTO> findByContratId(Long idContrat) {
        return repository.findByReservationsContratIdContrat(idContrat)
                .stream()
                .map(mapper::toVehiculeDto)
                .toList();
    }

    @Override
    public List<VehiculeDTO> findByMaintenanceId(Long idMaintenance) {
        return repository.findVehiculesByMaintenanceId(idMaintenance)
                .stream()
                .map(mapper::toVehiculeDto)
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Vehicule", id);
        }
        repository.deleteById(id);
    }

    private void validateVehicule(Vehicule vehicule) {
        if (vehicule.getImmatriculation() == null || vehicule.getImmatriculation().isBlank()) {
            throw new IllegalArgumentException("L'immatriculation est requise");
        }
        if (vehicule.getMarque() == null || vehicule.getMarque().isBlank()) {
            throw new IllegalArgumentException("La marque est requise");
        }
        if (vehicule.getModele() == null || vehicule.getModele().isBlank()) {
            throw new IllegalArgumentException("Le modele est requis");
        }
        if (vehicule.getCategorie() == null) {
            throw new IllegalArgumentException("La categorie du vehicule est requise");
        }
        if (vehicule.getStatut() == null) {
            throw new IllegalArgumentException("Le statut du vehicule est requis");
        }
        if (vehicule.getTarifJournalier() == null || vehicule.getTarifJournalier().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Le tarif journalier doit etre positif ou nul");
        }
    }

    private Vehicule getByIdOrThrow(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
    }
}

