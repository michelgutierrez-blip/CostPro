package com.sena.costpro.mappers;

import org.mapstruct.BeanMapping;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.costpro.dtos.TrabajadorDto;
import com.sena.costpro.models.usuarios.Trabajador;

@Mapper (componentModel = "spring")
public interface TrabajadorMapper {
    
     // Entidad -> DTO
    @Mapping(source = "nom", target = "nomb")
    @Mapping(source = "ape", target = "apell")
    @Mapping(source = "dir", target = "direc")
    @Mapping(source = "tel", target = "tele")
    @Mapping(source = "cor", target = "corre")
    @Mapping(source = "numDoc", target = "numeDoc")
    @Mapping(source = "tipDoc.id", target = "tipoDoc")
    @Mapping(source = "fecNa", target = "fechNaci") 
    @Mapping(target = "password", ignore = true)
    TrabajadorDto convierteaDto(Trabajador trabajador);

    // DTO -> Entidad
    @BeanMapping(builder = @Builder(disableBuilder = true))
    @Mapping(source = "nomb", target = "nom")
    @Mapping(source = "apell", target = "ape")
    @Mapping(source = "direc", target = "dir")
    @Mapping(source = "tele", target = "tel")
    @Mapping(source = "corre", target = "cor")
    @Mapping(source = "numeDoc", target = "numDoc")
    @Mapping(source = "fechNaci", target = "fecNa")
    @Mapping(target = "tipDoc", ignore = true) // el service lo busca por id
    Trabajador convierteaEntidad(TrabajadorDto trabajadorDto);

}
