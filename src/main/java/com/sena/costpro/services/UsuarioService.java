package com.sena.costpro.services;

import java.util.List;

import com.sena.costpro.dtos.UsuarioDto;
import com.sena.costpro.dtos.UsuarioDtoResponse;

public interface UsuarioService {

    
    // Registrar un nuevo usuario
    UsuarioDtoResponse guardar(UsuarioDto usuarioDto);

    // Listar todos los usuarios
    List<UsuarioDtoResponse> listarTodos();

    // Consultar usuario por ID
    UsuarioDtoResponse consultarPorId(Long id);

    // Actualizar usuario
    UsuarioDtoResponse actualizar(Long id, UsuarioDto usuarioDto);

    // Eliminar usuario
    void eliminar(Long id);

}
