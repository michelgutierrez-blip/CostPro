package com.sena.costpro.repositoryes.proveedor;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.costpro.models.proveedor.ProveedorInsumo;

public interface ProveedorInsumoRepository extends JpaRepository<ProveedorInsumo, Long> {

    boolean existsByProveedor_IdProveedorAndInsumo_IdInsumo(Long proveedorId, Long insumoId);

    List<ProveedorInsumo> findByProveedor_IdProveedor(Long proveedorId);

    List<ProveedorInsumo> findByInsumo_IdInsumo(Long insumoId);

}