package com.thiago.projetocinema.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.thiago.projetocinema.model.Reservation;
import com.thiago.projetocinema.model.Session;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // Verifica se já existe uma reserva para um determinado assento
    boolean existsBySessionAndSeat(Session session, String seat);

    // Retorna a quantidade total de reservas associadas a uma sessão.
    Long countBySession(Session session);

    // Verifica se existe ao menos uma reserva vinculada a uma sessão.
    boolean existsBySession(Session session);
}
