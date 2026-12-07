package com.sena.costpro.repositoryes.inventario;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.costpro.models.inventario.DetalleIngreso;

public interface DetalleIngresoRepository extends JpaRepository<DetalleIngreso, Long> {

    List<DetalleIngreso> findByIngreso_IdIngreso(Long idIngreso);

}