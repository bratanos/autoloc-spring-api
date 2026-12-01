package org.example.spring4ssa1.service;

import lombok.RequiredArgsConstructor;
import org.example.spring4ssa1.domain.Agence;
import org.example.spring4ssa1.exception.ResourceNotFoundException;
import org.example.spring4ssa1.repository.AgenceRepository;
import org.example.spring4ssa1.web.Mapper.AppMapper;
import org.example.spring4ssa1.web.dto.AgenceDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AgenceServiceImpl implements IAgenceService {

    private final AgenceRepository repository;
    private final AppMapper mapper;

    @Override
    public AgenceDTO create(AgenceDTO agenceDto) {
        Agence agence = mapper.toAgenceEntity(agenceDto);
        if (agence.getIdAgence() != null) {
            throw new IllegalArgumentException("La nouvelle agence ne doit pas contenir d'identifiant");
        }
        if (agence.getNom() == null || agence.getNom().isBlank()) {
            throw new IllegalArgumentException("Le nom de l'agence est requis");
        }
        return mapper.toAgenceDto(repository.save(agence));
    }

    @Override
    public AgenceDTO findById(Long id) {
        return mapper.toAgenceDto(getByIdOrThrow(id));
    }

    @Override
    public List<AgenceDTO> findAll() {
        return repository.findAll().stream().map(mapper::toAgenceDto).toList();
    }

    @Override
    public AgenceDTO update(Long id, AgenceDTO agenceDto) {
        Agence existing = getByIdOrThrow(id);
        Agence agence = mapper.toAgenceEntity(agenceDto);
        if (agence.getNom() == null || agence.getNom().isBlank()) {
            throw new IllegalArgumentException("Le nom de l'agence est requis");
        }
        existing.setNom(agence.getNom());
        existing.setVille(agence.getVille());
        existing.setAdresse(agence.getAdresse());
        existing.setTelephone(agence.getTelephone());
        // Ne pas écraser la collection vehicules ici
        return mapper.toAgenceDto(repository.save(existing));
    }

    @Override
    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Agence", id);
        }
        repository.deleteById(id);
    }

    private Agence getByIdOrThrow(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Agence", id));
    }
}
