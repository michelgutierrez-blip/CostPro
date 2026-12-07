package com.sena.costpro.repositoryes.inventario;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.costpro.models.inventario.Ingreso;

public interface IngresoRepository extends JpaRepository<Ingreso, Long> {

}