package com.sena.costpro.services.proveedor;

import java.util.List;

import com.sena.costpro.dtos.proveedor.ProveedorInsumoDto;

public interface ProveedorInsumoService {

    // Asociar un insumo a un proveedor con su precio de compra
    ProveedorInsumoDto guardar(ProveedorInsumoDto dto);

    // Listar todas las asociaciones
    List<ProveedorInsumoDto> listarTodos();

    // Insumos que vende un proveedor
    List<ProveedorInsumoDto> listarPorProveedor(Long proveedorId);

    // Proveedores que venden un insumo (sirve para comparar precios)
    List<ProveedorInsumoDto> listarPorInsumo(Long insumoId);

    // Consultar una asociación por ID
    ProveedorInsumoDto consultarPorId(Long id);

    // Cambiar el precio de compra y actualizar la fecha
    ProveedorInsumoDto actualizarPrecio(Long id, Double precioCompra);

    // Desactivar la asociación (borrado lógico)
    void eliminar(Long id);

}