package com.thiago.projetocinema.repository;


import com.thiago.projetocinema.model.Session;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

@Repository
public class SessionRepository {
    private JdbcTemplate jdbc;

    public SessionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<Session> sessionRowMapper = new RowMapper<>() {
        @Override
        public Session mapRow(ResultSet rs, int rowNum) throws SQLException {
            Session session = new Session();
            session.setId(rs.getLong("id"));
            session.setDate(rs.getDate("date").toLocalDate());
            session.setTime(rs.getTime("time").toLocalTime());
            return session;
        }
    };

    public List<Session> findAll() {
        String sql = "SELECT * FROM sessions";
        return jdbc.query(sql, sessionRowMapper);
    }

    public Session findById(Long id) {
        String sql = "SELECT * FROM sessions WHERE id = ?";
        return jdbc.queryForObject(sql, sessionRowMapper, id);
    }

    public List<Session> findByDate(LocalDate date) {
        String sql = "SELECT * FROM session WHERE date = ?";
        return jdbc.query(sql, sessionRowMapper, date);
    }

    public Session save(Session session) {
        String sql = "INSERT INTO session (date, time, movie_id, room_id) VALUES (?, ?, ?, ?)";
        jdbc.update(sql, session.getDate(), session.getTime(), session.getMovie().getId(), session.getRoom().getId());
        return session;
    }

    public void delete(Long id) {
        String sql = "DELETE FROM sessions WHERE id = ?";
        jdbc.update(sql, id);
    }

    public boolean existsBymovieId(Long movieId) {
        Integer count = jdbc.queryForObject("SELECT COUNT(*) FROM session WHERE movie_id = ?", Integer.class, movieId);
        return count != null && count > 0;
    }

    public boolean existsByroomId(Long roomId) {
        Integer count = jdbc.queryForObject("SELECT * FROM session WHERE room_id = ?", Integer.class, roomId);
        return count != null && count > 0;
    }

    public List<Session> findByRoomAndDate(Long roomId, LocalDate date) {
        String sql = "SELECT * FROM session WHERE room_id = ? AND date = ?";
        return jdbc.query(sql, sessionRowMapper, roomId, date);
    }
}






