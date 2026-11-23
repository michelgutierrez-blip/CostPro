package com.sena.costpro.mappers;

import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.costpro.dtos.ClienteDto;
import com.sena.costpro.models.usuarios.Cliente;

@Mapper(componentModel = "spring")
public interface ClienteMapper extends UsuarioMapper {

    @InheritConfiguration(name = "convierteaDto")
    @Mapping(target = "fechaRegistro", source = "fechaRegistro")
    ClienteDto convierteaDto(Cliente cliente);

    @InheritConfiguration(name = "convierteaEntidad")
    @Mapping(target = "fechaRegistro", source = "fechaRegistro")
    Cliente convierteaEntidad(ClienteDto clienteDto);

}
