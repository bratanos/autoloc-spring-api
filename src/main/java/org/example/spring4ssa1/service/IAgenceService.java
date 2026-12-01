package org.example.spring4ssa1.service;

import org.example.spring4ssa1.web.dto.AgenceDTO;
import java.util.List;

public interface IAgenceService {
    AgenceDTO create(AgenceDTO agence);
    AgenceDTO findById(Long id);
    List<AgenceDTO> findAll();
    AgenceDTO update(Long id, AgenceDTO agence);
    void deleteById(Long id);
}
