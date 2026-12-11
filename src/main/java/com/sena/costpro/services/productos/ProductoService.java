
package com.sena.costpro.services.productos;

import java.util.List;

import com.sena.costpro.dtos.productos.ProductoDto;

public interface ProductoService {

    ProductoDto guardar(ProductoDto productoDto);

    List<ProductoDto> listarTodos();

    List<ProductoDto> listarActivos();

    ProductoDto consultarPorId(Long id);

    ProductoDto actualizar(Long id, ProductoDto productoDto);

    void eliminar(Long id);
}
