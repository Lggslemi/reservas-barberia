package com.barberia.application.dto.request;

import com.barberia.domain.model.EstadoReserva;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudActualizarEstadoReserva {

    @NotNull(message = "El estado es obligatorio")
    private EstadoReserva estado;
}
