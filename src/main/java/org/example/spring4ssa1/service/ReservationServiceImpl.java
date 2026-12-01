package org.example.spring4ssa1.service;

import lombok.RequiredArgsConstructor;
import org.example.spring4ssa1.domain.Reservation;
import org.example.spring4ssa1.exception.ResourceNotFoundException;
import org.example.spring4ssa1.repository.ReservationRepository;
import org.example.spring4ssa1.web.Mapper.AppMapper;
import org.example.spring4ssa1.web.dto.ReservationDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ReservationServiceImpl implements IReservationService {

    private final ReservationRepository repository;
    private final AppMapper mapper;

    @Override
    public ReservationDTO create(ReservationDTO reservationDto) {
        Reservation reservation = mapper.toReservationEntity(reservationDto);
        if (reservation.getIdReservation() != null) {
            throw new IllegalArgumentException("La nouvelle reservation ne doit pas contenir d'identifiant");
        }
        validateReservation(reservation);
        return mapper.toReservationDto(repository.save(reservation));
    }

    @Override
    public ReservationDTO findById(Long id) {
        return mapper.toReservationDto(getByIdOrThrow(id));
    }

    @Override
    public List<ReservationDTO> findAll() {
        return repository.findAll().stream().map(mapper::toReservationDto).toList();
    }

    @Override
    public ReservationDTO update(Long id, ReservationDTO reservationDto) {
        Reservation existing = getByIdOrThrow(id);
        Reservation reservation = mapper.toReservationEntity(reservationDto);
        validateReservation(reservation);
        existing.setClient(reservation.getClient());
        existing.setVehicule(reservation.getVehicule());
        existing.setDateDebut(reservation.getDateDebut());
        existing.setDateFin(reservation.getDateFin());
        existing.setStatut(reservation.getStatut());
        return mapper.toReservationDto(repository.save(existing));
    }

    @Override
    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Reservation", id);
        }
        repository.deleteById(id);
    }

    private void validateReservation(Reservation reservation) {
        if (reservation.getDateDebut() != null && reservation.getDateFin() != null
                && reservation.getDateFin().isBefore(reservation.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin ne peut pas etre anterieure a la date de debut");
        }
    }

    private Reservation getByIdOrThrow(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Reservation", id));
    }
}

