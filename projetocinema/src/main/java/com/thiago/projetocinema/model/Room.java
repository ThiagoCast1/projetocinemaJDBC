package com.thiago.projetocinema.model;


public class Room {

    private Long id;
    private String nameRoom;
    private Integer number;
    private Integer capacity;
    private int rows;
    private int columns;

    public Room() {
    }

    public Room(Integer capacity, int columns, Long id, String nameRoom, Integer number, int rows) {
        this.capacity = capacity;
        this.columns = columns;
        this.id = id;
        this.nameRoom = nameRoom;
        this.number = number;
        this.rows = rows;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public int getColumns() {
        return columns;
    }

    public Long getId() {
        return id;
    }

    public String getNameRoom() {
        return nameRoom;
    }

    public Integer getNumber() {
        return number;
    }

    public int getRows() {
        return rows;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public void setColumns(int columns) {
        this.columns = columns;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNameRoom(String nameRoom) {
        this.nameRoom = nameRoom;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public void setRows(int rows) {
        this.rows = rows;
    }
}
