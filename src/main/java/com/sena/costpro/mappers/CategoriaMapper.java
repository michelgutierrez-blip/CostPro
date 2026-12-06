package com.sena.costpro.mappers;

import org.mapstruct.Mapper;

import com.sena.costpro.dtos.CategoriaDto;
import com.sena.costpro.models.productos.Categoria;

@Mapper(componentModel = "spring")
public interface CategoriaMapper {

    CategoriaDto convierteaDto(Categoria categoria);

    Categoria convierteaEntidad(CategoriaDto categoriaDto);
}
