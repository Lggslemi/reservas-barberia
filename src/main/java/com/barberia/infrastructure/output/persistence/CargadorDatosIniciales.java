package com.barberia.infrastructure.output.persistence;

import com.barberia.domain.model.Reserva;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;
import com.barberia.domain.port.in.CasoUsoReserva;

@Component
@RequiredArgsConstructor
public class CargadorDatosIniciales implements CommandLineRunner {

    private final CasoUsoReserva reservaUseCase;

    @Override
    public void run(String... args) {
        if (!reservaUseCase.listarReservas().isEmpty()) {
            return;
        }

        LocalDate base = LocalDate.now().plusDays(1);

        reservaUseCase.crearReserva(Reserva.builder()
                .nombreCliente("Juan Pérez")
                .telefono("3001234567")
                .servicio("Corte clásico")
                .fecha(base)
                .hora(LocalTime.of(9, 0))
                .observacion("Cliente nuevo")
                .build());

        reservaUseCase.crearReserva(Reserva.builder()
                .nombreCliente("María López")
                .telefono("3012223344")
                .servicio("Barba y perfilado")
                .fecha(base)
                .hora(LocalTime.of(10, 0))
                .observacion("Llegar puntual")
                .build());

        reservaUseCase.crearReserva(Reserva.builder()
                .nombreCliente("Carlos Ruiz")
                .telefono("3025556677")
                .servicio("Fade moderno")
                .fecha(base.plusDays(1))
                .hora(LocalTime.of(11, 30))
                .observacion("Prefiere degradado bajo")
                .build());
    }
}
