package com.adrieldev.application.mapper;

import com.adrieldev.domain.model.Vehiculo;
import com.adrieldev.web.dto.req.VehiculoRequestDto;
import com.adrieldev.web.dto.res.VehiculoResponseDto;

public interface VehiculoMapper {
    Vehiculo toEntity(VehiculoRequestDto requestDto);
    VehiculoResponseDto toDto(Vehiculo entidad);
}
