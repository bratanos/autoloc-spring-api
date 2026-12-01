package org.example.spring4ssa1.web.controller;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.spring4ssa1.service.IClientService;
import org.example.spring4ssa1.web.dto.ClientDTO;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
@Tag(name = "Clients", description = "Gestion des clients")
public class ClientController {

    private final IClientService clientService;

    @Operation(summary = "Lister les clients")
    @GetMapping
    public List<ClientDTO> findAll() {
        return clientService.findAll();
    }

    @Operation(summary = "Consulter un client")
  @ApiResponse(responseCode = "200", description = "Client trouvé")
                     @ApiResponse(responseCode = "404", description = "Client introuvable")
    @GetMapping("/{id}")
    public ClientDTO findById(@PathVariable Long id) {
        return clientService.findById(id);
    }

    @Operation(summary = "Créer un client")
    @ApiResponse(responseCode = "201", description = "Client créé")
                     @ApiResponse(responseCode = "400", description = "Données invalides")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClientDTO create(@Valid @RequestBody ClientDTO dto) {
        return clientService.create(dto);
    }

    @Operation(summary = "Modifier un client")
  @ApiResponse(responseCode = "200", description = "Client modifié")
                     @ApiResponse(responseCode = "404", description = "Client introuvable")
                     @ApiResponse(responseCode = "400", description = "Données invalides")
    @PutMapping("/{id}")
    public ClientDTO update(@PathVariable Long id, @Valid @RequestBody ClientDTO dto) {
        return clientService.update(id, dto);
    }

    @Operation(summary = "Supprimer un client")
   @ApiResponse(responseCode = "204", description = "Client supprimé")
                     @ApiResponse(responseCode = "404", description = "Client introuvable")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) { clientService.deleteById(id); }
}
