package com.sena.costpro.services.proveedor;

import java.util.List;

import com.sena.costpro.dtos.proveedor.ProveedorDto;

public interface ProveedorService {

    // Registrar un proveedor
    ProveedorDto guardar(ProveedorDto proveedorDto);

    // Listar todos los proveedores
    List<ProveedorDto> listarTodos();

    // Listar solo los proveedores activos
    List<ProveedorDto> listarActivos();

    // Consultar proveedor por ID
    ProveedorDto consultarPorId(Long id);

    // Actualizar proveedor
    ProveedorDto actualizar(Long id, ProveedorDto proveedorDto);

    // Desactivar proveedor (borrado lógico)
    void eliminar(Long id);

}