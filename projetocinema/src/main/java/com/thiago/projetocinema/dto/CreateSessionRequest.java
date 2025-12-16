package com.thiago.projetocinema.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateSessionRequest {

    @NotNull
    private Long movieId;

    @NotNull
    private Long roomId;

    @NotNull
    private LocalDate date;

    @NotNull
    private LocalTime time;
}
