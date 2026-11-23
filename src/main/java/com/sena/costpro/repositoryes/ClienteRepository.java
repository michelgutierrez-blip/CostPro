package com.sena.costpro.repositoryes;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.costpro.models.usuarios.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}
