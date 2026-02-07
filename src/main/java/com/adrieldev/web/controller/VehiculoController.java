package com.adrieldev.web.controller;

import com.adrieldev.application.service.VehiculoService;
import com.adrieldev.web.dto.req.VehiculoRequestDto;
import com.adrieldev.web.dto.req.VehiculoUpdateEstadoDto;
import com.adrieldev.web.dto.res.VehiculoResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehiculo")
@RequiredArgsConstructor
public class VehiculoController {
    private final VehiculoService service;

    @PostMapping
    public ResponseEntity<VehiculoResponseDto> create(@RequestBody VehiculoRequestDto requestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(requestDto));
    }
    @PatchMapping("/{id}/estado")
    public ResponseEntity<VehiculoResponseDto> actualizarEstado(@PathVariable("id") Long id,
                                                                @RequestBody VehiculoUpdateEstadoDto dto){
        return ResponseEntity.status(HttpStatus.OK).body(service.actualizarEstado(id, dto));
    }
    @GetMapping
    public ResponseEntity<List<VehiculoResponseDto>> listar(){
        return ResponseEntity.ok(service.listar());
    }
}