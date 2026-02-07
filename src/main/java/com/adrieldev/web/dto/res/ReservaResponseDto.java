package com.adrieldev.web.dto.res;

import java.time.LocalDate;

public record ReservaResponseDto(
        Long id,
        LocalDate fechaInicio,
        LocalDate fechaFin,
        String dni,
        String placa,
        String modelo,
        Double tarifaDiaria,
        Long diasAlquiler,
        Double tarifaTotal,
        String estadoReserva

) {
}
