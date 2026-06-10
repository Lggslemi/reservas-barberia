package com.barberia.domain.port.out;

import com.barberia.domain.model.EstadoReserva;
import com.barberia.domain.model.Reserva;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public interface PuertoRepositorioReserva {
    Reserva save(Reserva reserva);

    Optional<Reserva> findById(Long id);

    List<Reserva> findAll();

    boolean existsByFechaAndHoraAndEstadoNot(LocalDate fecha, LocalTime hora, EstadoReserva estado);
}
