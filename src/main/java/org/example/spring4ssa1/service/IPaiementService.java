package org.example.spring4ssa1.service;

import org.example.spring4ssa1.web.dto.PaiementDTO;
import java.util.List;

public interface IPaiementService {
    PaiementDTO findById(Long id);
    List<PaiementDTO> findAll();
}
