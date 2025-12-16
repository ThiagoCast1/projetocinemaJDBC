package com.thiago.projetocinema.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.thiago.projetocinema.dto.MovieDto;
import com.thiago.projetocinema.model.Movie;
import com.thiago.projetocinema.service.MovieService;

@RestController
@RequestMapping("/api/movies")
public class MovieController {
    public final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    // Responsável por listar todos os filmes cadastrados.
    @GetMapping
    public List<MovieDto> findAll() {
        return movieService.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // Responsável por cadastrar um novo filme.
    @PostMapping
    public MovieDto create(@RequestBody MovieDto movieDto) {
        Movie m = new Movie();
        m.setNameMovie(movieDto.nameMovie());
        m.setMinMovie(movieDto.minMovie());

        Movie saved = movieService.save(m);
        return toDTO(saved);
    }

    // Remove um filme pelo ID.
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        movieService.delete(id);
        return ResponseEntity.noContent().build();
    }

    private MovieDto toDTO(Movie m) {
        return new MovieDto(m.getId(),
                m.getNameMovie(),
                m.getMinMovie());
    }
}
