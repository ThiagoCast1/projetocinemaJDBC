package com.thiago.projetocinema.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.thiago.projetocinema.exception.NotFoundException;
import com.thiago.projetocinema.model.Room;
import com.thiago.projetocinema.repository.RoomRepository;
import com.thiago.projetocinema.repository.SessionRepository;

@Service
public class RoomService {
    private final RoomRepository roomRepository;
    private final SessionRepository sessionRepository;

    public RoomService(RoomRepository roomRepository, SessionRepository sessionRepository) {
        this.roomRepository = roomRepository;
        this.sessionRepository = sessionRepository;
    }

    // Retorna todas as salas do sistema
    public List<Room> findAll() {
        return roomRepository.findAll();
    }

    // Salvar uma nova sala no sistema
    public Room save(Room r) {
        return roomRepository.save(r);
    }

    // Procurar pelo ID
    public Room findById(Long id) {
        return roomRepository.findById(id).orElseThrow(() -> new NotFoundException("Sala nao encontrada"));
    }

    // Remove uma sala do sistema
    public void delete(Long id) {
        Room r = roomRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Sala Deletada"));

        boolean hasSessions = sessionRepository.existsByRoom(r);
        if (hasSessions) {
            throw new NotFoundException("Nao é possivel deletar a sala. Existem sessões vinculadas.");
        }
        roomRepository.delete(r);
    }
}
