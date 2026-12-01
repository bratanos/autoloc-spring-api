package org.example.spring4ssa1.web.dto;

import jakarta.validation.constraints.NotNull;

public record MaintenanceVehicleAssignmentDTO(
        @NotNull(message = "L'identifiant du vehicule est requis")
        Long vehiculeId
) {
}
