package com.adrieldev.web.dto.req;

import java.time.LocalDate;

public record ReservaRequestDto(
        LocalDate fechaInicio,
        LocalDate fechaFin,
        String dni,
        String placa
) {
}
