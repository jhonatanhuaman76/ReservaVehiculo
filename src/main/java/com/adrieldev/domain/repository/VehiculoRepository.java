package com.adrieldev.domain.repository;

import com.adrieldev.domain.model.Vehiculo;
import com.adrieldev.domain.model.enums.EstadoVehiculo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {
    Vehiculo findByPlaca(String placa);
    boolean existsByPlaca(String placa);
    boolean existsByPlacaAndEstadoVehiculo(String placa, EstadoVehiculo estadoVehiculo);
}
