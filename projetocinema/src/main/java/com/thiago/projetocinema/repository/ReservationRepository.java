package com.thiago.projetocinema.repository;


import com.thiago.projetocinema.model.Reservation;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class ReservationRepository {
    public final JdbcTemplate jdbc;

    public ReservationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<Reservation> reservationRowMapper = new RowMapper<>() {
        @Override
        public Reservation mapRow(ResultSet rs, int rowNum) throws SQLException {
            Reservation reservation = new Reservation();
            reservation.setId(rs.getLong("id"));
            reservation.getCreatedAt(rs.getDate("createdAt"));
            reservation.setCustomerName(rs.getString("customerName"));
            reservation.setSeat(rs.getString("seat"));
            return reservation;
        }
    };

    public List<Reservation> findAll() {
        String sql = "SELECT * FROM reservations";
        return jdbc.query(sql, reservationRowMapper);
    }

    public Reservation findById(Long id) {
        String sql = "SELECT * FROM reservations WHERE id = ?";
        return jdbc.queryForObject(sql, reservationRowMapper, id);
    }

    public Reservation save(Reservation reservation) {
        String sql = "INSERT INTO reservations(session_Id,seat,customer_name, created_at) VALUES(?,?,?,?)";
        jdbc.update(sql, reservation.getId(), reservation.getSeat(), reservation.getCustomerName(), reservation.getCreatedAt());
        return reservation;
    }

    public void delete(Long Id) {
        String sql = "DELETE FROM reservations WHERE id = ?";
        jdbc.update(sql, Id);
    }

    // Verifica se já existe uma reserva para um determinado assento
    public boolean existsBySessionAndSeat(Long sessionId, String seat) {
        Integer count = jdbc.queryForObject("SELECT COUNT(*) FROM reservations WHERE session_id AND seat = ?", Integer.class, sessionId, seat);
        return count != null && count > 0;
    }

    // Retorna a quantidade total de reservas associadas a uma sessão.
    public Long countBySession(Long sessionId) {
        Integer count = jdbc.queryForObject("SELECT COUNT(*) FROM reservations WHERE session_id = ?", Integer.class, sessionId);
        // Se count nao for nulo retonar count, caso o valor for nulo retorna 0
        return count != null ? count : 0L;
    }

    //Verifica se existe ao menos uma reserva vinculada a uma sessão.
    public boolean existsBySession(Long sessionId) {
        Integer count = jdbc.queryForObject("SELECT COUNT(*) FROM reservations WHERE session_id = ?", Integer.class, sessionId);
        return count != null && count > 0;
    }

}
