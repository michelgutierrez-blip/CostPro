package com.sena.costpro.services.inventario;

import java.util.List;

import com.sena.costpro.dtos.inventario.InsumoDto;

public interface InsumoService {

    // Registrar un insumo
    InsumoDto guardar(InsumoDto insumoDto);

    // Listar todos los insumos
    List<InsumoDto> listarTodos();

    // Consultar insumo por ID
    InsumoDto consultarPorId(Long id);

    // Actualizar insumo
    InsumoDto actualizar(Long id, InsumoDto insumoDto);

    // Eliminar insumo (borrado lógico: lo marca como inactivo)
    void eliminar(Long id);

}