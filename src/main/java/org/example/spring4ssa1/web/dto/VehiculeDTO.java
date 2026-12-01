package org.example.spring4ssa1.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.spring4ssa1.domain.CategorieVehicule;
import org.example.spring4ssa1.domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VehiculeDTO {
    private Long idVehicule;

    @NotBlank(message = "L'immatriculation est requise")
    private String immatriculation;

    @NotBlank(message = "La marque est requise")
    private String marque;

    @NotBlank(message = "Le modele est requis")
    private String modele;

    @NotNull(message = "La categorie du vehicule est requise")
    private CategorieVehicule categorie;

    @NotNull(message = "Le tarif journalier est requis")
    @PositiveOrZero(message = "Le tarif journalier doit etre positif ou nul")
    private BigDecimal tarifJournalier;

    @NotNull(message = "Le statut du vehicule est requis")
    private StatutVehicule statut;

    private Long agenceId;
    private Set<EquipementDTO> equipements = new HashSet<>();
}
