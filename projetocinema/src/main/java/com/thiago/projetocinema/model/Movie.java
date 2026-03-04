package com.thiago.projetocinema.model;



public class Movie {

    private Long id;
    private String nameMovie;
    private String descriptionMovie;
    private int minMovie;


    public Movie() {
    }

    public Movie(Long id, String nameMovie, String descriptionMovie, int minMovie) {
        this.id = id;
        this.nameMovie = nameMovie;
        this.descriptionMovie = descriptionMovie;
        this.minMovie = minMovie;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNameMovie() {
        return nameMovie;
    }

    public void setNameMovie(String nameMovie) {
        this.nameMovie = nameMovie;
    }
    public String getDescriptionMovie() {
        return descriptionMovie;
    }

    public void setDescriptionMovie(String descriptionMovie) {
        this.descriptionMovie = descriptionMovie;
    }

    public int getMinMovie() {
        return minMovie;
    }

    public void setMinMovie(int minMovie) {
        this.minMovie = minMovie;
    }
}
