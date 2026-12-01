package org.example.spring4ssa1;

import org.example.spring4ssa1.domain.*;
import org.example.spring4ssa1.web.Mapper.AppMapper;
import org.example.spring4ssa1.web.dto.*;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class AppMapperTest {

    private final AppMapper mapper = Mappers.getMapper(AppMapper.class);

    @Test
    void mapsVehiculeAndNullSafeAgence() {
        VehiculeDTO dto = new VehiculeDTO(
                null, "123 TUN 456", "Peugeot", "208",
                CategorieVehicule.CITADINE, new BigDecimal("85.00"),
                StatutVehicule.DISPONIBLE, null, Set.of()
        );
        Vehicule entity = mapper.toVehiculeEntity(dto);
        assertNull(entity.getAgence());
        assertEquals("123 TUN 456", entity.getImmatriculation());

        Agence agence = new Agence();
        agence.setIdAgence(7L);
        entity.setAgence(agence);
        Equipement eq = new Equipement();
        eq.setIdEquipement(2L);
        eq.setLibelle("GPS");
        entity.setEquipements(Set.of(eq));

        VehiculeDTO mappedBack = mapper.toVehiculeDto(entity);
        assertEquals(7L, mappedBack.getAgenceId());
        assertEquals(1, mappedBack.getEquipements().size());
        assertEquals("GPS", mappedBack.getEquipements().iterator().next().getLibelle());
    }

    @Test
    void mapsContratAndLinksPaiementsBackToContrat() {
        PaiementDTO paiementDTO = new PaiementDTO(null, new BigDecimal("200.00"), LocalDate.of(2026, 11, 2), ModePaiement.CARTE, null);
        ContratDTO dto = new ContratDTO(null, LocalDate.of(2026, 11, 2), new BigDecimal("500.00"), true, 3L, List.of(paiementDTO));

        Contrat contrat = mapper.toContratEntity(dto);
        assertNotNull(contrat.getReservation());
        assertEquals(3L, contrat.getReservation().getIdReservation());
        assertEquals(1, contrat.getPaiements().size());
        assertSame(contrat, contrat.getPaiements().get(0).getContrat());

        ContratDTO mappedBack = mapper.toContratDto(contrat);
        assertEquals(3L, mappedBack.getReservationId());
        assertEquals(1, mappedBack.getPaiements().size());
    }

    @Test
    void mapsReservationClientAndVehiculeIds() {
        ReservationDTO dto = new ReservationDTO(
                null, LocalDate.of(2026, 11, 1), LocalDate.of(2026, 11, 5),
                StatutReservation.CONFIRMEE, 10L, 20L
        );
        Reservation entity = mapper.toReservationEntity(dto);
        assertEquals(10L, entity.getClient().getIdClient());
        assertEquals(20L, entity.getVehicule().getIdVehicule());

        ReservationDTO back = mapper.toReservationDto(entity);
        assertEquals(10L, back.getClientId());
        assertEquals(20L, back.getVehiculeId());
    }
}
