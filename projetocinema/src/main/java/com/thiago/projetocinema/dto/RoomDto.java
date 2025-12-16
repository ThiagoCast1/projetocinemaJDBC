package com.thiago.projetocinema.dto;

import jakarta.persistence.criteria.CriteriaBuilder;

public record RoomDto(Long id, Integer number, Integer capacity) {
}
