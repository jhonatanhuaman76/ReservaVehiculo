package com.adrieldev.application.service.impl;

import com.adrieldev.application.exception.ErrorNegocio;
import com.adrieldev.application.mapper.VehiculoMapper;
import com.adrieldev.application.service.VehiculoService;
import com.adrieldev.domain.model.Vehiculo;
import com.adrieldev.domain.model.enums.EstadoVehiculo;
import com.adrieldev.domain.repository.VehiculoRepository;
import com.adrieldev.web.dto.req.VehiculoRequestDto;
import com.adrieldev.web.dto.req.VehiculoUpdateEstadoDto;
import com.adrieldev.web.dto.res.VehiculoResponseDto;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculoServiceImpl implements VehiculoService {
    private final VehiculoRepository repository;
    private final VehiculoMapper mapper;


    @Override
    @Transactional
    public VehiculoResponseDto crear(VehiculoRequestDto requestDto) {
        if (repository.existsByPlaca(requestDto.placa())){
            throw new ErrorNegocio("La placa: " + requestDto.placa()+ " ya existe en el sistema");
        }
        if (requestDto.tarifaDiaria() <= 0){
            throw new ErrorNegocio("La tarifa de la reserva debe de ser mayor a 1 sol");
        }
        Vehiculo vehiculo = mapper.toEntity(requestDto);
        return mapper.toDto(repository.save(vehiculo));
    }

    @Override
    @Transactional
    public VehiculoResponseDto actualizarEstado(Long id, VehiculoUpdateEstadoDto requestDto) {
        Vehiculo vehiculo = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Vehiculo no encontado"));
        vehiculo.setEstadoVehiculo(EstadoVehiculo.valueOf(requestDto.estadoVehiculo()));
        return mapper.toDto(vehiculo);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculoResponseDto> listar() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .toList();
    }
}
