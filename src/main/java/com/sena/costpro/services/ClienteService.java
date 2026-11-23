package com.sena.costpro.services;

import java.util.List;

import com.sena.costpro.dtos.ClienteDto;

public interface ClienteService {

    // Registrar un cliente
    ClienteDto guardar(ClienteDto clienteDto);

    // Listar todos los clientes
    List<ClienteDto> listarTodos();

    // Consultar cliente por ID
    ClienteDto consultarPorId(Long id);

    // Actualizar cliente
    ClienteDto actualizar(Long id, ClienteDto clienteDto);

    // Eliminar cliente
    void eliminar(Long id);

}
