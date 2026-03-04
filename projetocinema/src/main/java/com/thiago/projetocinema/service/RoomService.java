package com.thiago.projetocinema.service;

import com.thiago.projetocinema.exception.NotFoundException;
import com.thiago.projetocinema.model.Room;
import com.thiago.projetocinema.repository.RoomRepository;
import com.thiago.projetocinema.repository.SessionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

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
        Room room = roomRepository.findByID(id);
        if (room == null) {
            throw new NotFoundException("Sala nao encontrada");
        }
        return room;
    }

    // Remove uma sala do sistema
    public void delete(Long id) {
        Room room = roomRepository.findByID(id);

        // Verifica se a sala existe
        if (room == null) {
            throw new NotFoundException("Sala nao encontrada");
        }

        // Verifica se existem sessões vinculadas
        boolean hasSession = roomRepository.existsById(id);
        if (hasSession) {
            throw new NotFoundException("Não é possível deletar a sala. Existem sessões vinculadas.");
        }
        roomRepository.delete(id);
    }
}
