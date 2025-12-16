package com.thiago.projetocinema.dto;

public record ReservationDto(Long id, Long sessionId, String seat, String custorName) {
}
