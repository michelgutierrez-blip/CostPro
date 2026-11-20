package com.sena.costpro.repositoryes;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.costpro.models.usuarios.TipoDocumento;

public interface TipoDocRepository extends JpaRepository<TipoDocumento, Byte>{

}
