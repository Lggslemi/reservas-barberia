package com.barberia.domain.port.in;

import com.barberia.domain.model.EstadoReserva;
import com.barberia.domain.model.Reserva;

import java.util.List;

public interface CasoUsoReserva {
    Reserva crearReserva(Reserva reserva);

    List<Reserva> listarReservas();

    Reserva buscarPorId(Long id);

    Reserva cambiarEstado(Long id, EstadoReserva estado);

    Reserva cancelarReserva(Long id);
}
