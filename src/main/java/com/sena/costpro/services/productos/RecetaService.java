package com.sena.costpro.services.productos;

import java.util.List;

import com.sena.costpro.dtos.productos.RecetaDto;

public interface RecetaService {

    RecetaDto guardar(RecetaDto recetaDto);

    List<RecetaDto> listarTodos();

    RecetaDto consultarPorId(Long id);

    RecetaDto actualizar(Long id, RecetaDto recetaDto);

    void eliminar(Long id);
}