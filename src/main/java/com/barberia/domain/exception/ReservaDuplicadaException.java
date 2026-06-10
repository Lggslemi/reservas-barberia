package com.barberia.domain.exception;

public class ReservaDuplicadaException extends RuntimeException {
    public ReservaDuplicadaException(String fecha, String hora) {
        super("Ya existe una reserva para la fecha " + fecha + " y la hora " + hora);
    }
}
