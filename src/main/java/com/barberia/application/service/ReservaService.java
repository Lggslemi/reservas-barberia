package com.barberia.application.service;

import com.barberia.domain.exception.ReservaDuplicadaException;
import com.barberia.domain.exception.ReservaNoEncontradaException;
import com.barberia.domain.model.EstadoReserva;
import com.barberia.domain.model.Reserva;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import com.barberia.domain.port.out.PuertoRepositorioReserva;
import com.barberia.domain.port.in.CasoUsoReserva;

@Service
@RequiredArgsConstructor
@Transactional
public class ReservaService implements CasoUsoReserva {

    private final PuertoRepositorioReserva reservaRepositoryPort;

    @Override
    public Reserva crearReserva(Reserva reserva) {
        boolean ocupada = reservaRepositoryPort.existsByFechaAndHoraAndEstadoNot(
                reserva.getFecha(),
                reserva.getHora(),
                EstadoReserva.CANCELADA
        );

        if (ocupada) {
            throw new ReservaDuplicadaException(
                    reserva.getFecha().toString(),
                    reserva.getHora().toString()
            );
        }

        reserva.setEstado(EstadoReserva.PENDIENTE);
        reserva.setFechaCreacion(LocalDateTime.now());

        return reservaRepositoryPort.save(reserva);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Reserva> listarReservas() {
        return reservaRepositoryPort.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Reserva buscarPorId(Long id) {
        return reservaRepositoryPort.findById(id)
                .orElseThrow(() -> new ReservaNoEncontradaException(id));
    }

    @Override
    public Reserva cambiarEstado(Long id, EstadoReserva estado) {
        Reserva reserva = buscarPorId(id);
        reserva.setEstado(estado);
        return reservaRepositoryPort.save(reserva);
    }

    @Override
    public Reserva cancelarReserva(Long id) {
        return cambiarEstado(id, EstadoReserva.CANCELADA);
    }
}
