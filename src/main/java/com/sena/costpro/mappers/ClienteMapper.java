package com.sena.costpro.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.costpro.dtos.ClienteDto;
import com.sena.costpro.models.usuarios.Cliente;

@Mapper(componentModel = "spring")
public interface ClienteMapper {

    @Mapping(source = "nom", target = "nomb")
    @Mapping(source = "ape", target = "apell")
    @Mapping(source = "dir", target = "direc")
    @Mapping(source = "tel", target = "tele")
    @Mapping(source = "cor", target = "corre")
    @Mapping(source = "tipDoc.id", target = "tipoDoc")
    @Mapping(source = "numDoc", target = "numeDoc")
    @Mapping(source = "fecNa", target = "fechNaci")
    @Mapping(target = "password", ignore = true)
    ClienteDto convierteaDto(Cliente cliente);

    @Mapping(source = "nomb", target = "nom")
    @Mapping(source = "apell", target = "ape")
    @Mapping(source = "direc", target = "dir")
    @Mapping(source = "tele", target = "tel")
    @Mapping(source = "corre", target = "cor")
    @Mapping(source = "numeDoc", target = "numDoc")
    @Mapping(source = "fechNaci", target = "fecNa")
    Cliente convierteaEntidad(ClienteDto clienteDto);

}
