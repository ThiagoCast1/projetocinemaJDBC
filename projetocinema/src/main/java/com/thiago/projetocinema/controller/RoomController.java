package com.thiago.projetocinema.controller;

import com.thiago.projetocinema.dto.RoomDto;
import com.thiago.projetocinema.model.Room;
import com.thiago.projetocinema.service.RoomService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/room")
public class RoomController {
    public final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    // Responsável por listar todas as salas cadastradas.
    @GetMapping
    public List<RoomDto> findAll() {
        return roomService.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // Responsável por cadastrar uma nova sala.
    @PostMapping
    public RoomDto create(@RequestBody RoomDto roomDto) {
        Room r = new Room();
        r.setNumber(roomDto.number());
        r.setCapacity(roomDto.capacity());

        Room saved = roomService.save(r);
        return toDTO(saved);
    }

    // Remove uma sala pelo ID.
    public ResponseEntity<?> delete(@PathVariable Long id) {
        roomService.delete(id);
        return ResponseEntity.noContent().build();
    }

    private RoomDto toDTO(Room r) {
        return new RoomDto(r.getId(), r.getNumber(), r.getCapacity());
    }
}
