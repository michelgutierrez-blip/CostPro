package com.sena.costpro.repositoryes.proveedor;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.costpro.models.proveedor.Proveedor;

public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {

    boolean existsByNombreIgnoreCase(String nombre);

    List<Proveedor> findByEstadoTrue();

}