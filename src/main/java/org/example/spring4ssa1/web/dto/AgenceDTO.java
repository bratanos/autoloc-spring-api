package org.example.spring4ssa1.web.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AgenceDTO {
    private Long idAgence;

    @NotBlank(message = "Le nom de l'agence est requis")
    private String nom;

    private String ville;
    private String adresse;
    private String telephone;
}
