package org.example.spring4ssa1.service;

import lombok.RequiredArgsConstructor;
import org.example.spring4ssa1.domain.Contrat;
import org.example.spring4ssa1.exception.ResourceNotFoundException;
import org.example.spring4ssa1.repository.ContratRepository;
import org.example.spring4ssa1.web.Mapper.AppMapper;
import org.example.spring4ssa1.web.dto.ContratDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ContratServiceImpl implements IContratService {

    private final ContratRepository repository;
    private final AppMapper mapper;

    @Override
    public ContratDTO create(ContratDTO contratDto) {
        Contrat contrat = mapper.toContratEntity(contratDto);
        if (contrat.getIdContrat() != null) {
            throw new IllegalArgumentException("Le nouveau contrat ne doit pas contenir d'identifiant");
        }
        validateContrat(contrat);
        return mapper.toContratDto(repository.save(contrat));
    }

    @Override
    public ContratDTO findById(Long id) {
        return mapper.toContratDto(getByIdOrThrow(id));
    }

    @Override
    public List<ContratDTO> findAll() {
        return repository.findAll().stream().map(mapper::toContratDto).toList();
    }

    @Override
    public ContratDTO update(Long id, ContratDTO contratDto) {
        Contrat existing = getByIdOrThrow(id);
        Contrat contrat = mapper.toContratEntity(contratDto);
        validateContrat(contrat);
        existing.setReservation(contrat.getReservation());
        existing.setDateSignature(contrat.getDateSignature());
        existing.setMontantTotal(contrat.getMontantTotal());
        existing.setValide(contrat.isValide());
        return mapper.toContratDto(repository.save(existing));
    }

    @Override
    public List<ContratDTO> findByVehiculeId(Long idVehicule) {
        return repository.findByReservationVehiculeIdVehicule(idVehicule)
                .stream()
                .map(mapper::toContratDto)
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Contrat", id);
        }
        repository.deleteById(id);
    }

    private void validateContrat(Contrat contrat) {
        if (contrat.getReservation() == null || contrat.getReservation().getIdReservation() == null) {
            throw new IllegalArgumentException("La reservation associee au contrat est requise");
        }
        if (contrat.getMontantTotal() != null && contrat.getMontantTotal().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Le montant total du contrat ne peut pas etre negatif");
        }
    }

    private Contrat getByIdOrThrow(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Contrat", id));
    }
}

