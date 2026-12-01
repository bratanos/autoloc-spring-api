package org.example.spring4ssa1.service;

import lombok.RequiredArgsConstructor;
import org.example.spring4ssa1.domain.Employe;
import org.example.spring4ssa1.exception.ResourceNotFoundException;
import org.example.spring4ssa1.repository.EmployeRepository;
import org.example.spring4ssa1.web.Mapper.AppMapper;
import org.example.spring4ssa1.web.dto.EmployeDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeServiceImpl implements IEmployeService {

    private final EmployeRepository repository;
    private final AppMapper mapper;

    @Override
    public EmployeDTO create(EmployeDTO employeDto) {
        Employe employe = mapper.toEmployeEntity(employeDto);
        if (employe.getIdEmploye() != null) {
            throw new IllegalArgumentException("Le nouvel employé ne doit pas contenir d'identifiant");
        }
        validateEmploye(employe);
        return mapper.toEmployeDto(repository.save(employe));
    }

    @Override
    public EmployeDTO findById(Long id) {
        return mapper.toEmployeDto(getByIdOrThrow(id));
    }

    @Override
    public List<EmployeDTO> findAll() {
        return repository.findAll().stream().map(mapper::toEmployeDto).toList();
    }

    @Override
    public EmployeDTO update(Long id, EmployeDTO employeDto) {
        Employe existing = getByIdOrThrow(id);
        Employe employe = mapper.toEmployeEntity(employeDto);
        validateEmploye(employe);
        existing.setNom(employe.getNom());
        existing.setPrenom(employe.getPrenom());
        existing.setRole(employe.getRole());
        existing.setAgence(employe.getAgence());
        return mapper.toEmployeDto(repository.save(existing));
    }

    @Override
    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Employe", id);
        }
        repository.deleteById(id);
    }

    private void validateEmploye(Employe employe) {
        if (employe.getNom() == null || employe.getNom().isBlank()) {
            throw new IllegalArgumentException("Le nom de l'employé est requis");
        }
        if (employe.getRole() == null) {
            throw new IllegalArgumentException("Le rôle de l'employé est requis");
        }
    }

    private Employe getByIdOrThrow(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employe", id));
    }
}
