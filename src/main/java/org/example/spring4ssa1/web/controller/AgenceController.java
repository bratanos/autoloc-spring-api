package org.example.spring4ssa1.web.controller;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.spring4ssa1.service.IAgenceService;
import org.example.spring4ssa1.web.dto.AgenceDTO;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/agences")
@RequiredArgsConstructor
@Tag(name = "Agences", description = "Gestion des agences")
public class AgenceController {

    private final IAgenceService agenceService;

    @Operation(summary = "Lister les agences")
    @GetMapping
    public List<AgenceDTO> findAll() {
        return agenceService.findAll();
    }

    @Operation(summary = "Consulter une agence")

            @ApiResponse(responseCode = "200", description = "Agence trouvée")
            @ApiResponse(responseCode = "404", description = "Agence introuvable")

    @GetMapping("/{id}")
    public AgenceDTO findById(@PathVariable Long id) {
        return agenceService.findById(id);
    }

    @Operation(summary = "Créer une agence")

            @ApiResponse(responseCode = "201", description = "Agence créée")
            @ApiResponse(responseCode = "400", description = "Données invalides")

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AgenceDTO create(@Valid @RequestBody AgenceDTO dto) {
        return agenceService.create(dto);
    }

    @Operation(summary = "Modifier une agence")

            @ApiResponse(responseCode = "200", description = "Agence modifiée")
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
            @ApiResponse(responseCode = "400", description = "Données invalides")

    @PutMapping("/{id}")
    public AgenceDTO update(@PathVariable Long id, @Valid @RequestBody AgenceDTO dto) {
        return agenceService.update(id, dto);
    }

    @Operation(summary = "Supprimer une agence")

            @ApiResponse(responseCode = "204", description = "Agence supprimée")
            @ApiResponse(responseCode = "404", description = "Agence introuvable")

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        agenceService.deleteById(id);
    }
}
