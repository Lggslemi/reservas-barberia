package com.barberia.infrastructure.output.persistence;

import com.barberia.domain.model.EstadoReserva;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;

public interface RepositorioReservaJpa extends JpaRepository<ReservaEntidad, Long> {
    boolean existsByFechaAndHoraAndEstadoNot(LocalDate fecha, LocalTime hora, EstadoReserva estado);
}
