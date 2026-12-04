package com.sena.costpro.repositoryes.inventario;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.costpro.models.inventario.Insumo;

public interface InsumoRepository extends JpaRepository<Insumo, Long> {

    boolean existsByNombreInsumoIgnoreCase(String nombreInsumo);

    List<Insumo> findByActivoTrue();

}