package com.adrieldev.web.dto.res;

public record VehiculoResponseDto(
        Long id,
        String placa,
        String modelo,
        Double tarifaDiaria,
        String estadoVehiculo
) {
}
