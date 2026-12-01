package org.example.spring4ssa1.service;

import lombok.RequiredArgsConstructor;
import org.example.spring4ssa1.domain.Paiement;
import org.example.spring4ssa1.exception.ResourceNotFoundException;
import org.example.spring4ssa1.repository.PaiementRepository;
import org.example.spring4ssa1.web.Mapper.AppMapper;
import org.example.spring4ssa1.web.dto.PaiementDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PaiementServiceImpl implements IPaiementService {

    private final PaiementRepository repository;
    private final AppMapper mapper;

    @Override
    public PaiementDTO findById(Long id) {
        Paiement paiement = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Paiement", id));
        return mapper.toPaiementDto(paiement);
    }

    @Override
    public List<PaiementDTO> findAll() {
        return repository.findAll().stream().map(mapper::toPaiementDto).toList();
    }
}

