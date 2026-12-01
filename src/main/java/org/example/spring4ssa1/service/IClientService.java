package org.example.spring4ssa1.service;

import org.example.spring4ssa1.web.dto.ClientDTO;
import java.util.List;

public interface IClientService {
    ClientDTO create(ClientDTO client);
    ClientDTO findById(Long id);
    List<ClientDTO> findAll();
    ClientDTO update(Long id, ClientDTO client);
    void deleteById(Long id);
}
