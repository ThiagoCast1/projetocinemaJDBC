package com.thiago.projetocinema.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.thiago.projetocinema.dto.CreateSessionRequest;
import com.thiago.projetocinema.dto.SessionDto;
import com.thiago.projetocinema.model.Session;
import com.thiago.projetocinema.service.SessionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/sessions")
public class SessionController {
    private final SessionService sessionService;

    public SessionController(SessionService sessionService) {
        this.sessionService = sessionService;
    }

    // Responsável por listar todas as sessoes cadastrados.
    @GetMapping
    public List<SessionDto> findAll() {
        return sessionService.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    // Responsável por listar todas as sessoes pelo ID
    @GetMapping("/{id}")
    public SessionDto findById(@PathVariable Long id) {
        return toDTO(sessionService.findById(id));
    }

    // Responsável por listar todas as sessoes pela data
    @GetMapping("/date/{date}")
    public List<SessionDto> findByDate(@PathVariable String date) {
        return sessionService.findByDate(java.time.LocalDate.parse(date)).stream().map(this::toDTO)
                .collect(Collectors.toList());
    }

    // Responsável por listar todas as sessoes pelo filme
    @GetMapping("/movie/{movieId}")
    public List<SessionDto> findBymovie(@PathVariable Long movieId) {
        return sessionService.findByMovieId(movieId).stream().map(this::toDTO).collect(Collectors.toList());
    }

    // Responsável por cadastrar uma nova sessao
    @PostMapping
    public ResponseEntity<SessionDto> create(@Valid @RequestBody CreateSessionRequest req) {
        Session s = sessionService.create(req);
        return ResponseEntity.status(201).body(toDTO(s));
    }

    // Deleta uma sessao pelo ID
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        sessionService.delete(id);
        return ResponseEntity.noContent().build();
    }

    private SessionDto toDTO(Session s) {
        SessionDto dto = new SessionDto();
        dto.setId(s.getId());
        if (s.getMovie() != null) {
            dto.setMovieId(s.getMovie().getId());
            dto.setMovieTitle(s.getMovie().getDescriptionMovie());
        }
        if (s.getRoom() != null) {
            dto.setRoomId(s.getRoom().getId());
            dto.setNameRoom(s.getRoom().getNameRoom());
        }
        dto.setDate(s.getDate());
        dto.setTime(s.getTime());
        return dto;
    }
}
