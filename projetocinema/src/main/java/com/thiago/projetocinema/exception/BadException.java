package com.thiago.projetocinema.exception;

public class BadException extends RuntimeException {
    // Exceção usada quando a requisição é inválida.
    public BadException(String msg) {
        super(msg);
    }
}
