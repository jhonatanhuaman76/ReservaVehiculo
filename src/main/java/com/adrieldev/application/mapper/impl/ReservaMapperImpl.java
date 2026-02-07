package com.adrieldev.application.mapper.impl;

import com.adrieldev.application.mapper.ReservaMapper;
import com.adrieldev.domain.model.Reserva;
import com.adrieldev.domain.model.Vehiculo;
import com.adrieldev.domain.model.enums.EstadoReserva;
import com.adrieldev.web.dto.req.ReservaRequestDto;
import com.adrieldev.web.dto.res.ReservaResponseDto;
import org.springframework.stereotype.Component;

@Component
public class ReservaMapperImpl implements ReservaMapper {
    @Override
    public Reserva toEntity(ReservaRequestDto requestDto, Vehiculo vehiculo) {
        return Reserva.builder()
                .fechaInicio(requestDto.fechaInicio())
                .fechaFin(requestDto.fechaFin())
                .dni(requestDto.dni())
                .estadoReserva(EstadoReserva.PENDIENTE)
                .vehiculo(vehiculo)
                .build();
    }

    @Override
    public ReservaResponseDto toDto(Reserva entity, Long diasAlquiler, Double tarifaTotal) {
        return new ReservaResponseDto(
                entity.getId(), entity.getFechaInicio(), entity.getFechaFin(),entity.getDni(),
                entity.getVehiculo().getPlaca(), entity.getVehiculo().getModelo(),
                entity.getVehiculo().getTarifaDiaria(), diasAlquiler, tarifaTotal,
                entity.getEstadoReserva().name()
        );
    }
}
