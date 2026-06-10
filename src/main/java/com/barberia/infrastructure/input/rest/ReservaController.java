package com.barberia.infrastructure.input.rest;

import com.barberia.application.dto.request.SolicitudActualizarEstadoReserva;
import com.barberia.application.dto.request.SolicitudCrearReserva;
import com.barberia.application.dto.response.RespuestaReserva;
import com.barberia.application.mapper.ConvertidorReservaMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.barberia.domain.port.in.CasoUsoReserva;

@RestController
@RequestMapping("/api/v1/reservas")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ReservaController {

    private final CasoUsoReserva reservaUseCase;
    private final ConvertidorReservaMapper reservaMapper;

    @PostMapping
    public ResponseEntity<RespuestaReserva> crearReserva(@Valid @RequestBody SolicitudCrearReserva request) {
        var reservaGuardada = reservaUseCase.crearReserva(reservaMapper.toDomain(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(reservaMapper.toResponse(reservaGuardada));
    }

    @GetMapping
    public ResponseEntity<List<RespuestaReserva>> listarReservas() {
        var reservas = reservaUseCase.listarReservas()
                .stream()
                .map(reservaMapper::toResponse)
                .toList();

        return ResponseEntity.ok(reservas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RespuestaReserva> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(reservaMapper.toResponse(reservaUseCase.buscarPorId(id)));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<RespuestaReserva> cambiarEstado(
            @PathVariable Long id,
            @Valid @RequestBody SolicitudActualizarEstadoReserva request
    ) {
        var reservaActualizada = reservaUseCase.cambiarEstado(id, request.getEstado());
        return ResponseEntity.ok(reservaMapper.toResponse(reservaActualizada));
    }

    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<RespuestaReserva> cancelarReserva(@PathVariable Long id) {
        var reservaCancelada = reservaUseCase.cancelarReserva(id);
        return ResponseEntity.ok(reservaMapper.toResponse(reservaCancelada));
    }
}
