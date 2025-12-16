package com.thiago.projetocinema.exception;

public class NotFoundException extends RuntimeException {
    // Exceção usada quando um recurso NÃO é encontrado.
    public NotFoundException(String msg) {
        super(msg);
    }

}
