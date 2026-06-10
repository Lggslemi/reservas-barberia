package com.barberia.application.mapper;

import com.barberia.application.dto.request.SolicitudCrearReserva;
import com.barberia.application.dto.response.RespuestaReserva;
import com.barberia.domain.model.Reserva;
import org.springframework.stereotype.Component;

@Component
public class ConvertidorReservaMapper {

    public Reserva toDomain(SolicitudCrearReserva request) {
        return Reserva.builder()
                .nombreCliente(request.getNombreCliente())
                .telefono(request.getTelefono())
                .servicio(request.getServicio())
                .fecha(request.getFecha())
                .hora(request.getHora())
                .observacion(request.getObservacion())
                .build();
    }

    public RespuestaReserva toResponse(Reserva reserva) {
        return RespuestaReserva.builder()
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
}
