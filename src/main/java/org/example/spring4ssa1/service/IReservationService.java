package org.example.spring4ssa1.service;

import org.example.spring4ssa1.web.dto.ReservationDTO;
import java.util.List;

public interface IReservationService {
    ReservationDTO create(ReservationDTO reservation);
    ReservationDTO findById(Long id);
    List<ReservationDTO> findAll();
    ReservationDTO update(Long id, ReservationDTO reservation);
    void deleteById(Long id);
}
