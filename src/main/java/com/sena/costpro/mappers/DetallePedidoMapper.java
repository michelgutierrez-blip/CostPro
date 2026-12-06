package com.sena.costpro.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.costpro.dtos.DetallePedidoDto;
import com.sena.costpro.models.pedidos.DetallePedido;

@Mapper(componentModel = "spring")
public interface DetallePedidoMapper {

    @Mapping(source = "producto.id", target = "productoId")
    DetallePedidoDto convierteaDto(DetallePedido detallePedido);

    @Mapping(target = "pedido", ignore = true)
    @Mapping(target = "producto", ignore = true)
    DetallePedido convierteaEntidad(DetallePedidoDto detallePedidoDto);
}