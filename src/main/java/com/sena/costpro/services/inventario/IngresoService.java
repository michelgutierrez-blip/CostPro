package com.sena.costpro.services.inventario;

import java.util.List;

import com.sena.costpro.dtos.inventario.IngresoDto;

public interface IngresoService {

    // Registrar un ingreso completo (con sus detalles) y sumar el stock
    IngresoDto guardar(IngresoDto ingresoDto);

    // Listar todos los ingresos
    List<IngresoDto> listarTodos();

    // Consultar un ingreso por ID
    IngresoDto consultarPorId(Long id);

}