package org.example.spring4ssa1.web.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EquipementDTO {
    private Long idEquipement;

    @NotBlank(message = "Le libelle de l'equipement est requis")
    private String libelle;
}
