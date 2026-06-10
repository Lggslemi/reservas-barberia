package com.barberia.infrastructure.output.persistence;

import com.barberia.domain.model.EstadoReserva;
import com.barberia.domain.model.Reserva;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import com.barberia.domain.port.out.PuertoRepositorioReserva;

@Component
@RequiredArgsConstructor
public class AdaptadorPersistenciaReserva implements PuertoRepositorioReserva {

    private final RepositorioReservaJpa springDataReservaRepository;
    private final ConvertidorReservaJpaMapper reservaJpaMapper;

    @Override
    public Reserva save(Reserva reserva) {
        ReservaEntidad guardada = springDataReservaRepository.save(reservaJpaMapper.toEntity(reserva));
        return reservaJpaMapper.toDomain(guardada);
    }

    @Override
    public Optional<Reserva> findById(Long id) {
        return springDataReservaRepository.findById(id).map(reservaJpaMapper::toDomain);
    }

    @Override
    public List<Reserva> findAll() {
        return springDataReservaRepository.findAll()
                .stream()
                .map(reservaJpaMapper::toDomain)
                .toList();
    }

    @Override
    public boolean existsByFechaAndHoraAndEstadoNot(LocalDate fecha, LocalTime hora, EstadoReserva estado) {
        return springDataReservaRepository.existsByFechaAndHoraAndEstadoNot(fecha, hora, estado);
    }
}
