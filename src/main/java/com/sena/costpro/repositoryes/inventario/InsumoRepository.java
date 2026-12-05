package com.sena.costpro.repositoryes.inventario;

import org.springframework.data.jpa.repository.Query;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.costpro.models.inventario.Insumo;

public interface InsumoRepository extends JpaRepository<Insumo, Long> {

    boolean existsByNombreInsumoIgnoreCase(String nombreInsumo);

    List<Insumo> findByActivoTrue();

    @Query("SELECT i FROM Insumo i WHERE i.activo = true AND i.stock <= i.stockMinimo")
    List<Insumo> findStockBajo();

    List<Insumo> findByNombreInsumoContainingIgnoreCase(String nombreInsumo);
}