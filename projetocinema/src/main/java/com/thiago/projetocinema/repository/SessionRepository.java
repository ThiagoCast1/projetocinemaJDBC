package com.thiago.projetocinema.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.thiago.projetocinema.model.Movie;
import com.thiago.projetocinema.model.Room;
import com.thiago.projetocinema.model.Session;
import java.util.List;

import java.time.LocalDate;

@Repository
public interface SessionRepository extends JpaRepository<Session, Long> {
    List<Session> findByDate(LocalDate date);

    List<Session> findByRoomAndDate(Room room, LocalDate date);

     /**
     * Verifica se existe alguma sessão vinculada a um filme específico.
     * Usado para impedir exclusão indevida de filmes.
     */
    boolean existsByMovie(Movie movie);

      /**
     * Verifica se uma sala possui sessões vinculadas.
     * Usado antes de permitir a exclusão da sala.
     */
    boolean existsByRoom(Room room);

}
