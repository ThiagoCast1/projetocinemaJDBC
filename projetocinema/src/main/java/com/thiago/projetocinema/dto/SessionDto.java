package com.thiago.projetocinema.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SessionDto {
    private Long id;
    private Long movieId;
    private String movieTitle;
    private String nameRoom;
    private Long roomId;
    private LocalDate date;
    private LocalTime time;
}
