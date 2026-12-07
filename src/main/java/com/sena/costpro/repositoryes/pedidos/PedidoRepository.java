package com.sena.costpro.repositoryes.pedidos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.costpro.models.pedidos.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

}