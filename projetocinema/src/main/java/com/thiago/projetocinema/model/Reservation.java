package com.thiago.projetocinema.model;

import java.sql.Date;
import java.time.LocalDateTime;


public class Reservation {

    private Long id;
    private Session session;
    private String seat;
    private String customerName;
    private LocalDateTime createdAt;

    public Reservation() {
    }

    public Reservation(LocalDateTime createdAt, String customerName, Long id, String seat, Session session) {
        this.createdAt = createdAt;
        this.customerName = customerName;
        this.id = id;
        this.seat = seat;
        this.session = session;
    }

    public LocalDateTime getCreatedAt() {
        return this.createdAt;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Long getId() {
        return id;
    }

    public String getSeat() {
        return seat;
    }

    public Session getSession() {
        return session;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setSeat(String seat) {
        this.seat = seat;
    }

    public void setSession(Session session) {
        this.session = session;
    }

    public void getCreatedAt(Date createdAt) {
    }
}
