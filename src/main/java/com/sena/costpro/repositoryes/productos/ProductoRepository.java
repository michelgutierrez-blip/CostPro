package com.sena.costpro.repositoryes.productos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.costpro.models.productos.Producto;



public interface ProductoRepository extends JpaRepository<Producto, Long> {

}