package com.adrieldev.application.service;

import com.adrieldev.web.dto.req.ReservaRequestDto;
import com.adrieldev.web.dto.req.ReservaUpdateEstadoDto;
import com.adrieldev.web.dto.res.ReservaResponseDto;

import java.util.List;

public interface ReservaService {
    ReservaResponseDto reservar(ReservaRequestDto requestDto);
    ReservaResponseDto obtenerPorId(Long id);
    List<ReservaResponseDto> listar();
    ReservaResponseDto eliminarReserva(Long id, ReservaUpdateEstadoDto reservaUpdateEstadoDto);
}
