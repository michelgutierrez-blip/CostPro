package com.sena.costpro.services;

import java.util.List;

import com.sena.costpro.dtos.PedidoDto;

public interface PedidoService {

    PedidoDto guardar(PedidoDto pedidoDto);

    List<PedidoDto> listarTodos();

    PedidoDto consultarPorId(Long id);

    PedidoDto actualizar(Long id, PedidoDto pedidoDto);

    void eliminar(Long id);
}
