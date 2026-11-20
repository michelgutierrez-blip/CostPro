package com.sena.costpro.services;

import java.util.List;

import com.sena.costpro.dtos.UsuarioDto;

public interface UsuarioService {

    
    // Registrar un nuevo usuario
    UsuarioDto guardar(UsuarioDto usuarioDto);

    // Listar todos los usuarios
    List<UsuarioDto> listarTodos();

    // Consultar usuario por ID
    UsuarioDto consultarPorId(Long id);

    // Actualizar usuario
    UsuarioDto actualizar(Long id, UsuarioDto usuarioDto);

    // Eliminar usuario
    void eliminar(Long id);

}
