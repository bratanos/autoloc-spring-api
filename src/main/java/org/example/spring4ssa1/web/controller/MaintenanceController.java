package org.example.spring4ssa1.web.controller;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.spring4ssa1.service.IMaintenanceService;
import org.example.spring4ssa1.web.dto.MaintenanceDTO;
import org.example.spring4ssa1.web.dto.MaintenanceVehicleAssignmentDTO;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/maintenances")
@RequiredArgsConstructor
@Tag(name = "Maintenances", description = "Gestion des maintenances")
public class MaintenanceController {

    private final IMaintenanceService maintenanceService;

    @Operation(summary = "Lister les maintenances")
    @GetMapping
    public List<MaintenanceDTO> findAll() { return maintenanceService.findAll(); }

    @Operation(summary = "Consulter une maintenance")
    @ApiResponse(responseCode = "200", description = "Maintenance trouvée")
                     @ApiResponse(responseCode = "404", description = "Maintenance introuvable")
    @GetMapping("/{id}")
    public MaintenanceDTO findById(@PathVariable Long id) { return maintenanceService.findById(id); }

    @Operation(summary = "Créer une maintenance")
     @ApiResponse(responseCode = "201", description = "Maintenance créée")
                     @ApiResponse(responseCode = "400", description = "Données invalides")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MaintenanceDTO create(@Valid @RequestBody MaintenanceDTO dto) {
        return maintenanceService.create(dto);
    }

    @Operation(summary = "Modifier une maintenance")
   @ApiResponse(responseCode = "200", description = "Maintenance modifiée")
                     @ApiResponse(responseCode = "404", description = "Maintenance introuvable")
                     @ApiResponse(responseCode = "400", description = "Données invalides")
    @PutMapping("/{id}")
    public MaintenanceDTO update(@PathVariable Long id, @Valid @RequestBody MaintenanceDTO dto) {
        return maintenanceService.update(id, dto);
    }

    @Operation(summary = "Affecter une maintenance à un véhicule")

            @ApiResponse(responseCode = "200", description = "Maintenance affectée au véhicule")
            @ApiResponse(responseCode = "404", description = "Maintenance ou véhicule introuvable")
            @ApiResponse(responseCode = "400", description = "Données invalides")

    @PatchMapping("/{id}/vehicule")
    public MaintenanceDTO assignToVehicle(@PathVariable Long id, @Valid @RequestBody MaintenanceVehicleAssignmentDTO dto) {
        return maintenanceService.assignToVehicle(id, dto.vehiculeId());
    }

    @Operation(summary = "Lister les maintenances liées à un véhicule")
    @ApiResponse(responseCode = "200", description = "Liste des maintenances")
    @GetMapping("/by-vehicule/{vehiculeId}")
    public List<MaintenanceDTO> findByVehiculeId(@PathVariable Long vehiculeId) {
        return maintenanceService.findByVehiculeId(vehiculeId);
    }

    @Operation(summary = "Supprimer une maintenance")
    @ApiResponse(responseCode = "204", description = "Maintenance supprimée")
                    @ApiResponse(responseCode = "404", description = "Maintenance introuvable")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) { maintenanceService.deleteById(id); }
}
