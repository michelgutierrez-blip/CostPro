package com.sena.costpro.mappers.productos;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.costpro.dtos.productos.ProductoDto;
import com.sena.costpro.models.productos.Producto;

@Mapper(componentModel = "spring")
public interface ProductoMapper {

    @Mapping(source = "categoria.id", target = "categoriaId")
    ProductoDto convierteaDto(Producto producto);

    @Mapping(target = "categoria", ignore = true)
    Producto convierteaEntidad(ProductoDto productoDto);
}