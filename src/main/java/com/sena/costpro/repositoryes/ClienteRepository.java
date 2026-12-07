package com.sena.costpro.repositoryes;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.costpro.models.usuarios.Cliente;
import com.sena.costpro.models.usuarios.TipoDocumento;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    // Método para buscar un cliente por su número de documento
    Optional<Cliente> findByNumDoc(String numDoc);

    // es posible que dos usuario compartan el mismo numero de documento, pero el
    // tipo de documento es unico, por lo que se puede buscar un usuario por su
    // numero de documento y tipo de documento
    Optional<Cliente> findByTipDocAndNumDoc(String numDoc, TipoDocumento tipoDoc);
}
