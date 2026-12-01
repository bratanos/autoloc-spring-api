package org.example.spring4ssa1.service;

import java.util.List;
import org.example.spring4ssa1.web.dto.ContratDTO;
public interface IContratService {
    ContratDTO create(ContratDTO contrat);
    ContratDTO findById(Long id);
    List<ContratDTO> findAll();
    ContratDTO update(Long id, ContratDTO contrat);
    List<ContratDTO> findByVehiculeId(Long idVehicule);
    void deleteById(Long id);
}