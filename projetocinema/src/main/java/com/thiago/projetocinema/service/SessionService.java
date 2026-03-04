package com.thiago.projetocinema.service;

import com.thiago.projetocinema.dto.CreateSessionRequest;
import com.thiago.projetocinema.exception.ConflictException;
import com.thiago.projetocinema.exception.NotFoundException;
import com.thiago.projetocinema.model.Movie;
import com.thiago.projetocinema.model.Room;
import com.thiago.projetocinema.model.Session;
import com.thiago.projetocinema.repository.MovieRepository;
import com.thiago.projetocinema.repository.ReservationRepository;
import com.thiago.projetocinema.repository.RoomRepository;
import com.thiago.projetocinema.repository.SessionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SessionService {
    private final SessionRepository sessionRepository;
    private final MovieRepository movieRepository;
    private final RoomRepository roomRepository;
    private final ReservationRepository reservationRepository;

    public SessionService(SessionRepository sessionRepository, MovieRepository movieRepository,
                          RoomRepository roomRepository, ReservationRepository reservationRepository) {
        this.sessionRepository = sessionRepository;
        this.movieRepository = movieRepository;
        this.roomRepository = roomRepository;
        this.reservationRepository = reservationRepository;
    }

    public List<Session> findAll() {
        return sessionRepository.findAll();
    }

    public List<Session> findByDate(LocalDate date) {
        return sessionRepository.findByDate(date);
    }

    public Session findById(Long id) {
        Session session = sessionRepository.findById(id);
        if (session == null) {
            throw new NotFoundException("Sessao nao Encontrada");
        }
        return session;
    }


    public Session create(CreateSessionRequest req) {
        Movie movie = movieRepository.findById(req.getMovieId());
        if (movie == null) {
            throw new NotFoundException("Filme Nao encontrada");
        }


        Room room = roomRepository.findByID(req.getRoomId());
        if (room == null) {
            throw new NotFoundException("Sala Nao Encontrada");
        }


        // Calcula Intervalo da nova sessao
        LocalTime newStart = req.getTime();
        LocalTime newEnd = newStart.plusMinutes(movie.getMinMovie());

        // Pega todas sessoes ja existentes na mesma sala e data
        List<Session> sessions = sessionRepository.findByRoomAndDate(req.getRoomId(), req.getDate());

        // Verefica conflitos de intervalo de tempo
        for (Session existing : sessions) {
            LocalTime existStart = existing.getTime();
            LocalTime existEnd = existStart.plusMinutes(existing.getMovie().getMinMovie());

            boolean overlap = newStart.isBefore(existEnd) && existStart.isBefore(newEnd);

            if (overlap) {
                throw new ConflictException(
                        String.format("Conflito de horario com sessao existente (id=%d) das %s às %s", existing.getId(),
                                existStart, existEnd));
            }
        }

        // Sem conflito a sala cria e salva
        Session s = new Session();
        s.setMovie(movie);
        s.setRoom(room);
        s.setDate(req.getDate());
        s.setTime(req.getTime());
        return sessionRepository.save(s);
    }

    public void delete(Long id) {
        Session session = sessionRepository.findById(id);
        // Verifica se a sessao existe
        if (session == null) {
            throw new NotFoundException("Sessao nao Encontrada");
        }
        sessionRepository.delete(id);
    }

    // Transformar em DTOs no controller, aqui só retorno entidades
    public List<Session> findByMovieId(Long movieId) {
        return sessionRepository.findAll()
                .stream()
                .filter(s -> s.getMovie() != null && s.getMovie().getId().equals(movieId))
                .collect(Collectors.toList());
    }
}
