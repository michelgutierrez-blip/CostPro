package com.sena.costpro.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.costpro.dtos.UsuarioDto;
import com.sena.costpro.dtos.UsuarioDtoResponse;
import com.sena.costpro.models.usuarios.Usuario;

@Mapper (componentModel = "spring")
public interface UsuarioMapper {

    //convertir de DTO a Entidad
    @Mapping (source = "nom", target = "nomb")
    @Mapping (source = "ape", target = "apell")
    @Mapping (source = "dir", target = "direc")
    @Mapping (source = "tel", target = "tele")
    @Mapping (source = "numDoc", target = "numeDoc")
    @Mapping (source = "tipDoc.id", target = "tipoDoc")
    @Mapping (source = "fecNa", target = "fechNaci")
    UsuarioDtoResponse convierteaDto(Usuario usuario);

    @Mapping (source = "nomb", target = "nom")
    @Mapping (source = "apell", target = "ape")
    @Mapping (source = "direc", target = "dir")
    @Mapping (source = "tele", target = "tel")
    @Mapping (source = "numeDoc", target = "numDoc")
    @Mapping (source = "fechNaci", target = "fecNa")
    Usuario convierteaEntidad(UsuarioDto usuarioDto);
}
