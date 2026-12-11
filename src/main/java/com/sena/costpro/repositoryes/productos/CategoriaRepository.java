
package com.sena.costpro.repositoryes.productos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.costpro.models.productos.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    // Listar únicamente categorías activas
    List<Categoria> findByActivaTrue();

}
