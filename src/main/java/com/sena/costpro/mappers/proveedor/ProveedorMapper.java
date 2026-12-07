package com.sena.costpro.mappers.proveedor;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.costpro.dtos.proveedor.ProveedorDto;
import com.sena.costpro.models.proveedor.Proveedor;

@Mapper(componentModel = "spring")
public interface ProveedorMapper {

    ProveedorDto convierteaDto(Proveedor proveedor);

    @Mapping(target = "idProveedor", ignore = true)
    Proveedor convierteaEntidad(ProveedorDto proveedorDto);

}