
package com.sena.costpro.repositoryes.pedidos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.costpro.models.pedidos.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    // Listar los pedidos de un cliente, del más reciente al más antiguo
    List<Pedido> findByCliente_IdOrderByFechaPedidoDescIdDesc(Long clienteId);

}
