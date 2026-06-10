package com.barberia.domain.exception;

public class ReservaNoEncontradaException extends RuntimeException {
    public ReservaNoEncontradaException(Long id) {
        super("No existe una reserva con el id: " + id);
    }
}
