package com.sena.costpro.mappers.inventario;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.costpro.dtos.inventario.InsumoDto;
import com.sena.costpro.models.inventario.Insumo;

@Mapper(componentModel = "spring")
public interface InsumoMapper {

    InsumoDto convierteaDto(Insumo insumo);

    @Mapping(target = "idInsumo", ignore = true)
    Insumo convierteaEntidad(InsumoDto insumoDto);

}