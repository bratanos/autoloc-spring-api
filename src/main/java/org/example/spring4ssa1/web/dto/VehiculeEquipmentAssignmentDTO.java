package org.example.spring4ssa1.web.dto;

import jakarta.validation.constraints.NotNull;

public record VehiculeEquipmentAssignmentDTO(
        @NotNull(message = "L'identifiant de l'equipement est requis")
        Long equipementId
) {
}
