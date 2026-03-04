package com.thiago.projetocinema.service;

import com.thiago.projetocinema.exception.NotFoundException;
import com.thiago.projetocinema.model.Reservation;
import com.thiago.projetocinema.model.Session;
import com.thiago.projetocinema.repository.ReservationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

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
        Reservation reservation = reservationRepository.findById(id);

        //  Verifica se a reserva existe
        if (reservation == null) {
            throw new NotFoundException("Reserva Nao encontrada");
        }
        return reservation;
    }

    // Remove uma reserva do sistema
    public void delete(Long id) {
        Reservation reservation = reservationRepository.findById(id);
        if (reservation == null) {
            throw new NotFoundException("Reserva Nao encontrada");
        }
        reservationRepository.delete(id);
    }

    public boolean seatTaken(Session session, String seat) {
        return reservationRepository.existsBySessionAndSeat(session.getId(), seat);
    }

    /**
     * Cria uma nova reserva de assento para uma sessão.
     * REGRA DE NEGÓCIO:
     * Uma sessão não pode ter dois clientes no mesmo assento.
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

    // Retorna a quantidade total de reservas associadas a uma sessão específica.
    public Long countReservation(Session session) {
        return reservationRepository.countBySession(session.getId());
    }

    //  Verifica se uma sessão possui ao menos uma reserva vinculada.
    public boolean hasReservations(Session session) {
        return reservationRepository.existsBySession(session.getId());
    }
}
