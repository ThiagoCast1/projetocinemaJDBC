package com.thiago.projetocinema.model;

import java.time.LocalDate;
import java.time.LocalTime;



public class Session {

    private Long id;
    private Movie movie;
    private Room room;
    private LocalDate date;
    private LocalTime time;

    public Session() {
    }

    public Session(LocalDate date, Long id, Movie movie, Room room, LocalTime time) {
        this.date = date;
        this.id = id;
        this.movie = movie;
        this.room = room;
        this.time = time;
    }

    public LocalDate getDate() {
        return date;
    }

    public Long getId() {
        return id;
    }

    public Movie getMovie() {
        return movie;
    }

    public Room getRoom() {
        return room;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }
}
