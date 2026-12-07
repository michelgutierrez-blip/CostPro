package com.sena.costpro.dtos.productos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class CategoriaDto {

    private Long id;
    private String nombre;
    private Boolean activa;
    private String descripcion;
}