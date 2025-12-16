package com.thiago.projetocinema.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.thiago.projetocinema.exception.NotFoundException;
import com.thiago.projetocinema.model.Movie;
import com.thiago.projetocinema.repository.MovieRepository;
import com.thiago.projetocinema.repository.SessionRepository;

@Service
public class MovieService {
    private final MovieRepository movieRepository;
    private final SessionRepository sessionRepository;

    public MovieService(MovieRepository movieRepository, SessionRepository sessionRepository) {
        this.movieRepository = movieRepository;
        this.sessionRepository = sessionRepository;
    }

    // Retorna todos os filmes cadastrados
    public List<Movie> findAll() {
        return movieRepository.findAll();
    }

    // Salva um novo filme no sistema
    public Movie save(Movie m) {
        return movieRepository.save(m);
    }

    // Procurar pelo ID
    public Movie findByid(Long id) {
        return movieRepository.findById(id).orElseThrow(() -> new NotFoundException("Filme nao encontrado"));
    }

    // Remove um filme do sistema
    public void delete(Long id) {
        Movie m = movieRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Filme nao encontrado"));
        boolean hasSessions = sessionRepository.existsByMovie(m);
        if (hasSessions) {
            throw new NotFoundException("Nao é possivel deletar o filme. Existem sessões vinculadas.");
        }

        movieRepository.delete(m);
    }
}
