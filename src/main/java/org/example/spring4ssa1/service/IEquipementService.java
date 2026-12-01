package org.example.spring4ssa1.service;

import org.example.spring4ssa1.web.dto.EquipementDTO;
import java.util.List;

public interface IEquipementService {
    EquipementDTO create(EquipementDTO equipement);
    EquipementDTO findById(Long id);
    List<EquipementDTO> findAll();
    EquipementDTO update(Long id, EquipementDTO equipement);
    void deleteById(Long id);
}
