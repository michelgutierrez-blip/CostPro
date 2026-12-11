
package com.sena.costpro.services.pedidos;

import java.util.List;

import com.sena.costpro.dtos.pedidos.PedidoDto;

public interface PedidoService {

    PedidoDto guardar(PedidoDto pedidoDto);

    List<PedidoDto> listarTodos();

    // Listar los pedidos del cliente autenticado
    List<PedidoDto> listarMisPedidos(String username);

    PedidoDto consultarPorId(Long id);

    PedidoDto actualizar(Long id, PedidoDto pedidoDto);

    void eliminar(Long id);
}
