package com.thiago.projetocinema.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.thiago.projetocinema.exception.NotFoundException;
import com.thiago.projetocinema.model.Reservation;
import com.thiago.projetocinema.model.Session;
import com.thiago.projetocinema.repository.ReservationRepository;

@Service
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final SessionService sessionService;

    public ReservationService(ReservationRepository reservationRepository, SessionService sessionService) {
        this.reservationRepository = reservationRepository;
        this.sessionService = sessionService;
    }

    // Salva uma nova reserva no sistema
    public Reservation create(Reservation r) {
        return reservationRepository.save(r);
    }

    // Retorna todas as reservas do sistema
    public List<Reservation> findAll(Session s) {
        return reservationRepository.findAll();
    }

    // Procurar pelo id
    public Reservation findById(Long id) {
        return reservationRepository.findById(id).orElseThrow(() -> new NotFoundException("Reserva nao Encontrada"));
    }

    // Remove uma reserva do sistema
    public void delete(Long id) {
        Reservation r = reservationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Reserva nao encontrada"));
        reservationRepository.delete(r);
    }

    public boolean seatTaken(Session session, String seat) {
        return reservationRepository.existsBySessionAndSeat(session, seat);
    }

     /**
     * Cria uma nova reserva de assento para uma sessão.
     *
     * REGRA DE NEGÓCIO:
     * - Uma sessão não pode ter dois clientes no mesmo assento.
     */
    public Reservation reserve(Long sessionID, String seat, String customerName) {
        Session session = sessionService.findById(sessionID);
        if (session == null)
            throw new IllegalArgumentException("Sessao Nao Encontrada");
        if (seatTaken(session, seat))
            throw new IllegalStateException("Assento ja ocupado");

        Reservation r = new Reservation();
        r.setSession(session);
        r.setSeat(seat);
        r.setCustomerName(customerName);
        return reservationRepository.save(r);
    }

    public Long countReservation(Session session) {
        return reservationRepository.countBySession(session);
    }
}
