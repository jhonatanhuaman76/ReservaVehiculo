package com.adrieldev.web.dto.req;

public record VehiculoRequestDto(
        String placa,
        String modelo,
        Double tarifaDiaria
) {
}
