package com.thiago.projetocinema.controller;

import com.thiago.projetocinema.dto.ReservationDto;
import com.thiago.projetocinema.model.Reservation;
import com.thiago.projetocinema.model.Session;
import com.thiago.projetocinema.service.ReservationService;
import com.thiago.projetocinema.service.SessionService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {
    private ReservationService reservationService;
    private SessionService sessionService;

    public ReservationController(ReservationService reservationService, SessionService sessionService) {
        this.reservationService = reservationService;
        this.sessionService = sessionService;
    }

    // Responsável por listar todas as reservas cadastradas.
    @GetMapping("/session/{sessionId}")
    public List<ReservationDto> findAll(@PathVariable Long sessionId) {
        Session s = sessionService.findById(sessionId);
        return reservationService.findAll(s)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());

    }

    @GetMapping("/count/{sessionId}")
    public Long count(@PathVariable Long sessionId) {
        Session s = sessionService.findById(sessionId);
        return reservationService.countReservation(s);
    }

    // Responsável por cadastrar uma reserva.
    @PostMapping
    public ReservationDto create(@RequestBody ReservationDto dto) {
        Reservation r = reservationService.reserve(dto.sessionId(), dto.seat(), dto.custorName());
        return toDTO(r);
    }

    // Remove uma reserva pelo ID
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        reservationService.delete(id);
        return ResponseEntity.noContent().build();
    }

    private ReservationDto toDTO(Reservation r) {
        return new ReservationDto(r.getId(),
                r.getSession().getId(),
                r.getSeat(),
                r.getCustomerName());
    }
}
