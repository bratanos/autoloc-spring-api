package org.example.spring4ssa1.service;

import lombok.RequiredArgsConstructor;
import org.example.spring4ssa1.domain.Client;
import org.example.spring4ssa1.exception.ResourceNotFoundException;
import org.example.spring4ssa1.repository.ClientRepository;
import org.example.spring4ssa1.web.Mapper.AppMapper;
import org.example.spring4ssa1.web.dto.ClientDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ClientServiceImpl implements IClientService {

    private final ClientRepository repository;
    private final AppMapper mapper;

    @Override
    public ClientDTO create(ClientDTO clientDto) {
        Client client = mapper.toClientEntity(clientDto);
        if (client.getIdClient() != null) {
            throw new IllegalArgumentException("Le nouveau client ne doit pas contenir d'identifiant");
        }
        validateClient(client);
        return mapper.toClientDto(repository.save(client));
    }

    @Override
    public ClientDTO findById(Long id) {
        return mapper.toClientDto(getByIdOrThrow(id));
    }

    @Override
    public List<ClientDTO> findAll() {
        return repository.findAll().stream().map(mapper::toClientDto).toList();
    }

    @Override
    public ClientDTO update(Long id, ClientDTO clientDto) {
        Client existing = getByIdOrThrow(id);
        Client client = mapper.toClientEntity(clientDto);
        validateClient(client);
        existing.setNom(client.getNom());
        existing.setPrenom(client.getPrenom());
        existing.setEmail(client.getEmail());
        existing.setTelephone(client.getTelephone());
        existing.setNumPermis(client.getNumPermis());
        existing.setDateInscription(client.getDateInscription());
        return mapper.toClientDto(repository.save(existing));
    }

    @Override
    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Client", id);
        }
        repository.deleteById(id);
    }

    private void validateClient(Client client) {
        if (client.getNom() == null || client.getNom().isBlank()) {
            throw new IllegalArgumentException("Le nom du client est requis");
        }
        if (client.getEmail() == null || client.getEmail().isBlank()) {
            throw new IllegalArgumentException("L'email du client est requis");
        }
    }

    private Client getByIdOrThrow(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Client", id));
    }
}

