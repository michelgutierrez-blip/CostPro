package com.sena.costpro.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.costpro.dtos.RecetaDto;
import com.sena.costpro.models.productos.Receta;

@Mapper(componentModel = "spring")
public interface RecetaMapper {

    @Mapping(source = "producto.id", target = "productoId")
    RecetaDto convierteaDto(Receta receta);

    @Mapping(target = "producto", ignore = true)
    Receta convierteaEntidad(RecetaDto recetaDto);
}
