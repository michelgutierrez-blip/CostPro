package com.sena.costpro.repositoryes.ventas;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.costpro.models.ventas.Venta;

public interface VentaRepository extends JpaRepository<Venta, Long> {

}