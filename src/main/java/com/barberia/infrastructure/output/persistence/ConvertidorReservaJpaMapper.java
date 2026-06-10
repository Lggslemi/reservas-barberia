package com.barberia.infrastructure.output.persistence;

import com.barberia.domain.model.Reserva;
import org.springframework.stereotype.Component;

@Component
public class ConvertidorReservaJpaMapper {

    public ReservaEntidad toEntity(Reserva reserva) {
        return ReservaEntidad.builder()
                .id(reserva.getId())
                .nombreCliente(reserva.getNombreCliente())
                .telefono(reserva.getTelefono())
                .servicio(reserva.getServicio())
                .fecha(reserva.getFecha())
                .hora(reserva.getHora())
                .estado(reserva.getEstado())
                .observacion(reserva.getObservacion())
                .fechaCreacion(reserva.getFechaCreacion())
                .build();
    }

    public Reserva toDomain(ReservaEntidad entity) {
        return Reserva.builder()
                .id(entity.getId())
                .nombreCliente(entity.getNombreCliente())
                .telefono(entity.getTelefono())
                .servicio(entity.getServicio())
                .fecha(entity.getFecha())
                .hora(entity.getHora())
                .estado(entity.getEstado())
                .observacion(entity.getObservacion())
                .fechaCreacion(entity.getFechaCreacion())
                .build();
    }
}
