package com.thiago.projetocinema.exception;

public class ConflictException extends RuntimeException {
    // Exceção usada quando ocorre um CONFLITO de regra de negócio.
    public ConflictException(String msg) {
        super(msg);
    }

}
