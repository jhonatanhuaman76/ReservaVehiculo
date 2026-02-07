package com.adrieldev.application.service;

import com.adrieldev.web.dto.req.VehiculoRequestDto;
import com.adrieldev.web.dto.req.VehiculoUpdateEstadoDto;
import com.adrieldev.web.dto.res.VehiculoResponseDto;

import java.util.List;

public interface VehiculoService {
    VehiculoResponseDto crear(VehiculoRequestDto requestDto);
    VehiculoResponseDto actualizarEstado(Long id, VehiculoUpdateEstadoDto requestDto);
    List<VehiculoResponseDto> listar();
}
