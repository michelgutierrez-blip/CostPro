package com.sena.costpro.repositoryes.productos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.costpro.models.productos.Receta;

public interface RecetaRepository extends JpaRepository<Receta, Long> {

}
