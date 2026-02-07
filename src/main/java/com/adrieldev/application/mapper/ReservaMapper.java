package com.adrieldev.application.mapper;

import com.adrieldev.domain.model.Reserva;
import com.adrieldev.domain.model.Vehiculo;
import com.adrieldev.web.dto.req.ReservaRequestDto;
import com.adrieldev.web.dto.res.ReservaResponseDto;

public interface ReservaMapper {
    Reserva toEntity(ReservaRequestDto requestDto, Vehiculo vehiculo);
    ReservaResponseDto toDto(Reserva entity, Long diasAlquiler, Double tarifaTotal);
}
