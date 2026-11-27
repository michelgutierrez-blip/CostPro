package com.sena.costpro.repositoryes;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.costpro.models.usuarios.auth.Rol;

public interface RolRepository extends JpaRepository<Rol, Byte> {

    // Metodo paraa buscar un rol por su nombre
    Optional<Rol> findByNombre(String nombre);

}
