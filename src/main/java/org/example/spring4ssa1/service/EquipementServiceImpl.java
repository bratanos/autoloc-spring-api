package org.example.spring4ssa1.service;

import lombok.RequiredArgsConstructor;
import org.example.spring4ssa1.domain.Equipement;
import org.example.spring4ssa1.exception.ResourceNotFoundException;
import org.example.spring4ssa1.repository.EquipementRepository;
import org.example.spring4ssa1.web.Mapper.AppMapper;
import org.example.spring4ssa1.web.dto.EquipementDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EquipementServiceImpl implements IEquipementService {

    private final EquipementRepository repository;
    private final AppMapper mapper;

    @Override
    public EquipementDTO create(EquipementDTO equipementDto) {
        Equipement equipement = mapper.toEquipementEntity(equipementDto);
        if (equipement.getIdEquipement() != null) {
            throw new IllegalArgumentException("Le nouvel equipement ne doit pas contenir d'identifiant");
        }
        validateEquipement(equipement);
        return mapper.toEquipementDto(repository.save(equipement));
    }

    @Override
    public EquipementDTO findById(Long id) {
        return mapper.toEquipementDto(getByIdOrThrow(id));
    }

    @Override
    public List<EquipementDTO> findAll() {
        return repository.findAll().stream().map(mapper::toEquipementDto).toList();
    }

    @Override
    public EquipementDTO update(Long id, EquipementDTO equipementDto) {
        Equipement existing = getByIdOrThrow(id);
        Equipement equipement = mapper.toEquipementEntity(equipementDto);
        validateEquipement(equipement);
        existing.setLibelle(equipement.getLibelle());
        return mapper.toEquipementDto(repository.save(existing));
    }

    @Override
    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Equipement", id);
        }
        repository.deleteById(id);
    }

    private void validateEquipement(Equipement equipement) {
        if (equipement.getLibelle() == null || equipement.getLibelle().isBlank()) {
            throw new IllegalArgumentException("Le libelle de l'equipement est requis");
        }
    }

    private Equipement getByIdOrThrow(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Equipement", id));
    }
}

