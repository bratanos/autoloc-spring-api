package org.example.spring4ssa1.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.spring4ssa1.domain.RoleEmploye;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeDTO {
    private Long idEmploye;

    @NotBlank(message = "Le nom de l'employe est requis")
    private String nom;

    private String prenom;

    @NotNull(message = "Le role de l'employe est requis")
    private RoleEmploye role;

    private Long agenceId;
}
