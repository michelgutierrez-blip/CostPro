package com.sena.costpro.mappers.productos;

import org.mapstruct.Mapper;

import com.sena.costpro.dtos.productos.CategoriaDto;
import com.sena.costpro.models.productos.Categoria;

@Mapper(componentModel = "spring")
public interface CategoriaMapper {

    CategoriaDto convierteaDto(Categoria categoria);

    Categoria convierteaEntidad(CategoriaDto categoriaDto);
}
