package com.adrieldev.application.mapper.impl;

import com.adrieldev.application.mapper.VehiculoMapper;
import com.adrieldev.domain.model.Vehiculo;
import com.adrieldev.domain.model.enums.EstadoVehiculo;
import com.adrieldev.web.dto.req.VehiculoRequestDto;
import com.adrieldev.web.dto.res.VehiculoResponseDto;
import org.springframework.stereotype.Component;

@Component
public class VehiculoMapperImpl implements VehiculoMapper {
    @Override
    public Vehiculo toEntity(VehiculoRequestDto requestDto) {
        return Vehiculo.builder()
                .placa(requestDto.placa())
                .modelo(requestDto.modelo())
                .tarifaDiaria(requestDto.tarifaDiaria())
                .estadoVehiculo(EstadoVehiculo.DISPONIBLE)
                .build();
    }

    @Override
    public VehiculoResponseDto toDto(Vehiculo entidad) {
        return new VehiculoResponseDto(
                entidad.getId(), entidad.getPlaca(),
                entidad.getModelo(), entidad.getTarifaDiaria(),
                entidad.getEstadoVehiculo().name()
        );
    }
}
