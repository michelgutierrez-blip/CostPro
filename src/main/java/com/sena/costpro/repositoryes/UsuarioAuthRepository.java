package com.sena.costpro.repositoryes;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.costpro.models.usuarios.auth.UsuarioAuth;

public interface UsuarioAuthRepository extends JpaRepository<UsuarioAuth, Long> {

    // Metodo para verificar si un usuario ya existe en la base de datos 
    boolean existsByUser(String user);

}
