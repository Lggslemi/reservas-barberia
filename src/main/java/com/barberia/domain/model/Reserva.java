package com.barberia.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Reserva {
    private Long id;
    private String nombreCliente;
    private String telefono;
    private String servicio;
    private LocalDate fecha;
    private LocalTime hora;
    private EstadoReserva estado;
    private String observacion;
    private LocalDateTime fechaCreacion;
}
