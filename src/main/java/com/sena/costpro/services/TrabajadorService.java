package com.sena.costpro.services;

import java.util.List;

import com.sena.costpro.dtos.TrabajadorDto;

public interface TrabajadorService {

    // Registrar un nuevo trabajador
    TrabajadorDto guardar(TrabajadorDto trabajadorDto);

    // Listar todos los trabajadores
    List<TrabajadorDto> listarTodos();

    // Consultar trabajador por ID
    TrabajadorDto consultarPorId(Long id);

    // Actualizar trabajador
    TrabajadorDto actualizar(Long id, TrabajadorDto trabajadorDto);

    // Eliminar trabajador
    void eliminar(Long id);

}