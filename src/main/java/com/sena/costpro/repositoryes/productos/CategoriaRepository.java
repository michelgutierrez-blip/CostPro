package com.sena.costpro.repositoryes.productos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.costpro.models.productos.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

}