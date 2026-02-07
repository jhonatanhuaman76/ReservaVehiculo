package com.adrieldev.application.service.impl;

import com.adrieldev.application.exception.ErrorNegocio;
import com.adrieldev.application.mapper.ReservaMapper;
import com.adrieldev.application.service.ReservaService;
import com.adrieldev.domain.model.Reserva;
import com.adrieldev.domain.model.Vehiculo;
import com.adrieldev.domain.model.enums.EstadoReserva;
import com.adrieldev.domain.model.enums.EstadoVehiculo;
import com.adrieldev.domain.repository.ReservaRepository;
import com.adrieldev.domain.repository.VehiculoRepository;
import com.adrieldev.web.dto.req.ReservaRequestDto;
import com.adrieldev.web.dto.req.ReservaUpdateEstadoDto;
import com.adrieldev.web.dto.res.ReservaResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.temporal.ChronoUnit;
import java.util.List;
@Service
@RequiredArgsConstructor
public class ReservaServiceImpl implements ReservaService {
    private final ReservaRepository reservaRepository;
    private final VehiculoRepository vehiculoRepository;
    private final ReservaMapper reservaMapper;

    @Override
    @Transactional
    public ReservaResponseDto reservar(ReservaRequestDto requestDto) {
        if (!vehiculoRepository.existsByPlacaAndEstadoVehiculo(requestDto.placa(), EstadoVehiculo.DISPONIBLE)){
            throw new ErrorNegocio("La placa: " + requestDto.placa() + " no está disponible");
        }
        Vehiculo vehiculo = vehiculoRepository.findByPlaca(requestDto.placa());
        Long diasAlquiler = ChronoUnit.DAYS.between(requestDto.fechaInicio(), requestDto.fechaFin());
        Double tarifaTotal = diasAlquiler * vehiculo.getTarifaDiaria();
        Reserva reserva = reservaMapper.toEntity(requestDto,vehiculo);
        vehiculo.setEstadoVehiculo(EstadoVehiculo.NO_DISPONIBLE);
        reservaRepository.save(reserva);
        vehiculoRepository.save(vehiculo);
        return reservaMapper.toDto(reserva, diasAlquiler, tarifaTotal);
    }

    @Override
    @Transactional(readOnly = true)
    public ReservaResponseDto obtenerPorId(Long id) {
        Reserva reserva = reservaRepository.findById(id).orElseThrow(()-> new ErrorNegocio("La reserva no existe"));
        Long diasAlquiler = ChronoUnit.DAYS.between(reserva.getFechaInicio(), reserva.getFechaFin());
        Double tarifaDiaria = diasAlquiler * reserva.getVehiculo().getTarifaDiaria();
        return reservaMapper.toDto(reserva, diasAlquiler, tarifaDiaria);
    }

    @Override
    public List<ReservaResponseDto> listar() {
        return reservaRepository.findAll()
                .stream()
                .map(this::mapToDtoConTarifas)
                .toList();
    }

    @Override
    public ReservaResponseDto eliminarReserva(Long id, ReservaUpdateEstadoDto reservaUpdateEstadoDto) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(()-> new ErrorNegocio("La reserva no existe"));

        reserva.setEstadoReserva(EstadoReserva.valueOf(reservaUpdateEstadoDto.estadoReserva()));

        Long diasAlquiler = ChronoUnit.DAYS.between(reserva.getFechaInicio(), reserva.getFechaFin());
        Double tarifaDiaria = diasAlquiler * reserva.getVehiculo().getTarifaDiaria();
        reservaRepository.save(reserva);
        return reservaMapper.toDto(reserva, diasAlquiler, tarifaDiaria);
    }

    private ReservaResponseDto mapToDtoConTarifas(Reserva reserva) {
        long diasAlquiler = ChronoUnit.DAYS.between(reserva.getFechaInicio(), reserva.getFechaFin());
        double tarifaTotal = diasAlquiler * reserva.getVehiculo().getTarifaDiaria();
        return reservaMapper.toDto(reserva, diasAlquiler, tarifaTotal);
    }
}
