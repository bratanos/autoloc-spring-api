package org.example.spring4ssa1.web.Mapper;

import org.example.spring4ssa1.domain.*;
import org.example.spring4ssa1.web.dto.*;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface AppMapper {

    // Agence
    @Mapping(target = "vehicules", ignore = true)
    @Mapping(target = "employes", ignore = true)
    Agence toAgenceEntity(AgenceDTO dto);

    AgenceDTO toAgenceDto(Agence entity);

    // Client
    @Mapping(target = "reservations", ignore = true)
    Client toClientEntity(ClientDTO dto);

    ClientDTO toClientDto(Client entity);

    // Contrat
    @Mapping(target = "reservation", source = "reservationId", qualifiedByName = "reservationFromId")
    Contrat toContratEntity(ContratDTO dto);

    @Mapping(target = "reservationId", source = "reservation.idReservation")
    ContratDTO toContratDto(Contrat entity);

    @AfterMapping
    default void linkContratPaiements(@MappingTarget Contrat contrat) {
        if (contrat.getPaiements() != null) {
            for (Paiement paiement : contrat.getPaiements()) {
                paiement.setContrat(contrat);
            }
        }
    }

    // Employe
    @Mapping(target = "agence", source = "agenceId", qualifiedByName = "agenceFromId")
    Employe toEmployeEntity(EmployeDTO dto);

    @Mapping(target = "agenceId", source = "agence.idAgence")
    EmployeDTO toEmployeDto(Employe entity);

    // Equipement
    @Mapping(target = "vehicules", ignore = true)
    Equipement toEquipementEntity(EquipementDTO dto);

    EquipementDTO toEquipementDto(Equipement entity);

    // Maintenance
    @Mapping(target = "vehicule", source = "vehiculeId", qualifiedByName = "vehiculeFromId")
    Maintenance toMaintenanceEntity(MaintenanceDTO dto);

    @Mapping(target = "vehiculeId", source = "vehicule.idVehicule")
    MaintenanceDTO toMaintenanceDto(Maintenance entity);

    // Paiement
    @Mapping(target = "contrat", source = "contratId", qualifiedByName = "contratFromId")
    Paiement toPaiementEntity(PaiementDTO dto);

    @Mapping(target = "contratId", source = "contrat.idContrat")
    PaiementDTO toPaiementDto(Paiement entity);

    // Reservation
    @Mapping(target = "client", source = "clientId", qualifiedByName = "clientFromId")
    @Mapping(target = "vehicule", source = "vehiculeId", qualifiedByName = "vehiculeFromId")
    @Mapping(target = "contrat", ignore = true)
    Reservation toReservationEntity(ReservationDTO dto);

    @Mapping(target = "clientId", source = "client.idClient")
    @Mapping(target = "vehiculeId", source = "vehicule.idVehicule")
    ReservationDTO toReservationDto(Reservation entity);

    // Vehicule
    @Mapping(target = "agence", source = "agenceId", qualifiedByName = "agenceFromId")
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Vehicule toVehiculeEntity(VehiculeDTO dto);

    @Mapping(target = "agenceId", source = "agence.idAgence")
    VehiculeDTO toVehiculeDto(Vehicule entity);

    @Named("agenceFromId")
    default Agence agenceFromId(Long id) {
        if (id == null) {
            return null;
        }
        Agence agence = new Agence();
        agence.setIdAgence(id);
        return agence;
    }

    @Named("clientFromId")
    default Client clientFromId(Long id) {
        if (id == null) {
            return null;
        }
        Client client = new Client();
        client.setIdClient(id);
        return client;
    }

    @Named("vehiculeFromId")
    default Vehicule vehiculeFromId(Long id) {
        if (id == null) {
            return null;
        }
        Vehicule vehicule = new Vehicule();
        vehicule.setIdVehicule(id);
        return vehicule;
    }

    @Named("reservationFromId")
    default Reservation reservationFromId(Long id) {
        if (id == null) {
            return null;
        }
        Reservation reservation = new Reservation();
        reservation.setIdReservation(id);
        return reservation;
    }

    @Named("contratFromId")
    default Contrat contratFromId(Long id) {
        if (id == null) {
            return null;
        }
        Contrat contrat = new Contrat();
        contrat.setIdContrat(id);
        return contrat;
    }
}
