package org.example.spring4ssa1.web.controller;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.spring4ssa1.service.IReservationService;
import org.example.spring4ssa1.web.dto.ReservationDTO;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
@Tag(name = "Réservations", description = "Gestion des réservations")
public class ReservationController {

    private final IReservationService reservationService;

    @Operation(summary = "Lister les réservations")
    @GetMapping
    public List<ReservationDTO> findAll() {
        return reservationService.findAll();
    }

    @Operation(summary = "Consulter une réservation")

            @ApiResponse(responseCode = "200", description = "Réservation trouvée")
            @ApiResponse(responseCode = "404", description = "Réservation introuvable")

    @GetMapping("/{id}")
    public ReservationDTO findById(@PathVariable Long id) {
        return reservationService.findById(id);
    }

    @Operation(summary = "Créer une réservation")

            @ApiResponse(responseCode = "201", description = "Réservation créée")
            @ApiResponse(responseCode = "400", description = "Données invalides")

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReservationDTO create(@Valid @RequestBody ReservationDTO dto) {
        return reservationService.create(dto);
    }

    @Operation(summary = "Modifier une réservation")

            @ApiResponse(responseCode = "200", description = "Réservation modifiée")
            @ApiResponse(responseCode = "404", description = "Réservation introuvable")
            @ApiResponse(responseCode = "400", description = "Données invalides")

    @PutMapping("/{id}")
    public ReservationDTO update(@PathVariable Long id, @Valid @RequestBody ReservationDTO dto) {
        return reservationService.update(id, dto);
    }

    @Operation(summary = "Supprimer une réservation")

            @ApiResponse(responseCode = "204", description = "Réservation supprimée")
            @ApiResponse(responseCode = "404", description = "Réservation introuvable")

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        reservationService.deleteById(id);
    }
}
