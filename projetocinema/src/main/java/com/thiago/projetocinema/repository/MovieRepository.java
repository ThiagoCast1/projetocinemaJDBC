package com.thiago.projetocinema.repository;


import com.thiago.projetocinema.model.Movie;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;


@Repository
public class MovieRepository {
    private final JdbcTemplate jdbc;

    // Injeto a dependecia usando o construtor.
    public MovieRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // Converter a linha do banco em objeto movie.
    private final RowMapper<Movie> movieRowMapper = new RowMapper<>() {
        @Override
        public Movie mapRow(ResultSet rs, int rowNum) throws SQLException {
            Movie movie = new Movie();
            movie.setId(rs.getLong("id"));
            movie.setNameMovie(rs.getString("nameMovie"));
            movie.setDescriptionMovie(rs.getString("descriptionMovie"));
            movie.setMinMovie(rs.getInt("minMovie"));
            return movie;
        }
    };

    // Seleciona tudo da tabela movies
    public List<Movie> findAll() {
        String sql = "SELECT * FROM movies";
        return jdbc.query(sql, movieRowMapper);
    }

    // Seleciona a tabela pelo id
    public Movie findById(Long id) {
        String sql = "SELECT * FROM movies WHERE id = ?";
        return jdbc.queryForObject(sql, movieRowMapper, id);
    }

    // Salva um filme
    public Movie save(Movie movie) {
        String sql = "INSERT INTO movies (name_movie,description_movie, min_movie) VALUES (?, ?, ?)";
        jdbc.update(sql, movie.getNameMovie(), movie.getDescriptionMovie(), movie.getMinMovie());
        return movie;
    }

    // Deleta um Filme
    public void delete(Long id) {
        String sql = "DELETE FROM movies WHERE id = ?";
        jdbc.update(sql, id);
    }

    // Verifica se existe um filme cadastrado no banco de dados com o ID informado.
    // Executa uma consulta SQL usando COUNT(*) para contar quantos registros existem na tabela
    public boolean existsById(Long id) {
        String sql = "SELECT COUNT(*) FROM movies WHERE id = ?";
        Integer count = jdbc.queryForObject(sql, Integer.class, id);
        return count != null && count > 0;
    }
}
