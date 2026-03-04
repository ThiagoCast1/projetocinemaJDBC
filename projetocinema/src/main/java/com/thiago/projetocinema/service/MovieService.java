package com.thiago.projetocinema.service;

import com.thiago.projetocinema.exception.NotFoundException;
import com.thiago.projetocinema.model.Movie;
import com.thiago.projetocinema.repository.MovieRepository;
import com.thiago.projetocinema.repository.SessionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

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
    public Movie save(Movie movie) {
        return movieRepository.save(movie);
    }

    // Procurar pelo ID
    public Movie findById(Long id) {
        Movie movie = movieRepository.findById(id);
        if (movie == null) {
            throw new NotFoundException("Filme não encontrado");
        }
        return movie;
    }

    // Remove um filme do sistema
    public void delete(Long id) {
        Movie movie = movieRepository.findById(id);

        // Verifica se o filme existe
        if (movie == null) {
            throw new NotFoundException("Filme Nao encontrado");
        }

        // Verifica se existem sessões vinculadas
        boolean hasSession = movieRepository.existsById(id);
        if (hasSession) {
            throw new RuntimeException("Não é possível deletar o filme. Existem sessões vinculadas.");
        }
        movieRepository.delete(id);
    }
}
