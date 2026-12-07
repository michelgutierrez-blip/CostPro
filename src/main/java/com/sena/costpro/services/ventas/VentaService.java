package com.sena.costpro.services.ventas;

import java.util.List;

import com.sena.costpro.dtos.ventas.VentaDto;

public interface VentaService {

    // Registrar una venta completa (con sus detalles) y descontar el stock
    VentaDto guardar(VentaDto ventaDto);

    // Listar todas las ventas
    List<VentaDto> listarTodos();

    // Consultar una venta por ID
    VentaDto consultarPorId(Long id);

    // Anular una venta y devolver el stock
    VentaDto anular(Long id);
}