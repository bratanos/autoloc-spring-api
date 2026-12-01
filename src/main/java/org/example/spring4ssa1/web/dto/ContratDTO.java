package org.example.spring4ssa1.web.dto;

import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContratDTO {
    private Long idContrat;
    private LocalDate dateSignature;

    @PositiveOrZero(message = "Le montant total du contrat ne peut pas etre negatif")
    private BigDecimal montantTotal;

    private boolean valide;
    private Long reservationId;
    private List<PaiementDTO> paiements = new ArrayList<>();
}
