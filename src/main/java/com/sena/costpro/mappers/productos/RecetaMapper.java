package com.sena.costpro.mappers.productos;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.costpro.dtos.productos.RecetaDto;
import com.sena.costpro.models.productos.Receta;

@Mapper(componentModel = "spring")
public interface RecetaMapper {

    @Mapping(source = "producto.id", target = "productoId")
    @Mapping(source = "insumo.idInsumo", target = "insumoId")
    RecetaDto convierteaDto(Receta receta);

    @Mapping(target = "producto", ignore = true)
    @Mapping(target = "insumo", ignore = true)
    Receta convierteaEntidad(RecetaDto recetaDto);
}