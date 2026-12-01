package org.example.spring4ssa1.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClientDTO {
    private Long idClient;

    @NotBlank(message = "Le nom du client est requis")
    private String nom;

    private String prenom;

    @NotBlank(message = "L'email du client est requis")
    @Email(message = "L'email du client est invalide")
    private String email;

    private String telephone;
    private String numPermis;
    private LocalDate dateInscription;
}
