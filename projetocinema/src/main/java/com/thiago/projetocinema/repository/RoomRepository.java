package com.thiago.projetocinema.repository;


import com.thiago.projetocinema.model.Room;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;


@Repository
public class RoomRepository {
    private final JdbcTemplate jdbc;

    public RoomRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // Converter a linha do banco em objeto room.
    private final RowMapper<Room> roomRowMapper = new RowMapper<>() {
        @Override
        public Room mapRow(ResultSet rs, int rowNum) throws SQLException {
            Room room = new Room();
            room.setId(rs.getLong("id"));
            room.setNameRoom(rs.getString("nameRoom"));
            room.setNumber(rs.getInt("number"));
            room.setCapacity(rs.getInt("capacity"));
            return room;
        }
    };

    // Lista a tabela sala
    public List<Room> findAll() {
        String sql = "SELECT * FROM rooms";
        return jdbc.query(sql, roomRowMapper);
    }

    // Seleciona a tabela pelo id
    public Room findByID(Long id) {
        String sql = "SELECT * FROM rooms WHERE id = ?";
        return jdbc.queryForObject(sql, roomRowMapper, id);
    }

    // Salva uma sala
    public Room save(Room room) {
        jdbc.update("INSERT INTO rooms(nameRoom,number,capacity) VALUES(?,?,?)", room.getNameRoom(), room.getNumber(), room.getCapacity());
        return room;
    }

    // Deleta uma sala
    public void delete(Long id) {
        String sql = "DELETE FROM rooms WHERE id = ?";
        jdbc.update(sql, id);
    }

    // Verifica se existe um registro na tabela rooms com o id informado.
    public Boolean existsById(Long id) {
        Integer count = jdbc.queryForObject("SELECT COUNT(*) FROM rooms WHERE id = ?", Integer.class, id);
        // retorna verdadeiro se existir pelo menos um registro com esse id
        return count != null && count > 0;
    }
}
