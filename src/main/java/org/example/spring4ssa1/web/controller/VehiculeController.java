package org.example.spring4ssa1.web.controller;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.spring4ssa1.service.IVehiculeService;

import org.example.spring4ssa1.web.dto.VehiculeDTO;
import org.example.spring4ssa1.web.dto.VehiculeEquipmentAssignmentDTO;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
@Tag(name = "Véhicules", description = "Gestion des véhicules")
public class VehiculeController {


    private final IVehiculeService vehiculeService;

    @Operation(summary = "Lister les véhicules")
    @GetMapping
    public List<VehiculeDTO> findAll() {
        return vehiculeService.findAll();
    }

    @Operation(summary = "Consulter un véhicule")

            @ApiResponse(responseCode = "200", description = "Véhicule trouvé")
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")

    @GetMapping("/{id}")
    public VehiculeDTO findById(@PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @Operation(summary = "Créer un véhicule")

            @ApiResponse(responseCode = "201", description = "Véhicule créé")
            @ApiResponse(responseCode = "400", description = "Données invalides")

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeDTO create(@Valid @RequestBody VehiculeDTO vehiculeDTO) {
        return vehiculeService.create(vehiculeDTO);
    }

    @Operation(summary = "Modifier un véhicule")

            @ApiResponse(responseCode = "200", description = "Véhicule modifié")
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
            @ApiResponse(responseCode = "400", description = "Données invalides")

    @PutMapping("/{id}")
    public VehiculeDTO update(@PathVariable Long id, @Valid @RequestBody VehiculeDTO vehiculeDTO) {
        return vehiculeService.update(id, vehiculeDTO);
    }

    @Operation(summary = "Affecter un équipement à un véhicule")

            @ApiResponse(responseCode = "200", description = "Équipement affecté au véhicule")
            @ApiResponse(responseCode = "404", description = "Véhicule ou équipement introuvable")
            @ApiResponse(responseCode = "400", description = "Données invalides")

    @PatchMapping("/{id}/equipement")
    public VehiculeDTO assignEquipment(@PathVariable Long id, @Valid @RequestBody VehiculeEquipmentAssignmentDTO dto) {
        return vehiculeService.assignEquipment(id, dto.equipementId());
    }

    @Operation(summary = "Lister les véhicules liés à un contrat")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules")
    @GetMapping("/by-contrat/{idContrat}")
    public List<VehiculeDTO> findByContratId(@PathVariable Long idContrat) {
        return vehiculeService.findByContratId(idContrat);
    }

    @Operation(summary = "Lister les véhicules liés à une maintenance")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules")
    @GetMapping("/by-maintenance/{maintenanceId}")
    public List<VehiculeDTO> findByMaintenanceId(@PathVariable Long maintenanceId) {
        return vehiculeService.findByMaintenanceId(maintenanceId);
    }

    @Operation(summary = "Supprimer un véhicule")

            @ApiResponse(responseCode = "204", description = "Véhicule supprimé")
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    @Operation(summary = "Consulter un véhicule avec DTO")
    @GetMapping("/{id}/dto")
    public VehiculeDTO findByIdDTo(@PathVariable Long id) {
        return vehiculeService.findById(id);
    }
}