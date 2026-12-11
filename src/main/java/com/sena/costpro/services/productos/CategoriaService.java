
package com.sena.costpro.services.productos;

import java.util.List;

import com.sena.costpro.dtos.productos.CategoriaDto;

public interface CategoriaService {

    CategoriaDto guardar(CategoriaDto categoriaDto);

    List<CategoriaDto> listarTodos();

    // Listar únicamente categorías activas
    List<CategoriaDto> listarActivas();

    CategoriaDto consultarPorId(Long id);

    CategoriaDto actualizar(Long id, CategoriaDto categoriaDto);

    void eliminar(Long id);
}
