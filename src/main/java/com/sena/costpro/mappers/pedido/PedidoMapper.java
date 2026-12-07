package com.sena.costpro.mappers.pedido;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.costpro.dtos.pedidos.PedidoDto;
import com.sena.costpro.models.pedidos.Pedido;

@Mapper(componentModel = "spring", uses = DetallePedidoMapper.class)
public interface PedidoMapper {

    @Mapping(source = "cliente.id", target = "clienteId")
    @Mapping(source = "trabajador.id", target = "trabajadorId")
    PedidoDto convierteaDto(Pedido pedido);

    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "trabajador", ignore = true)
    @Mapping(target = "detalles", ignore = true)
    Pedido convierteaEntidad(PedidoDto pedidoDto);
}