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
public class ProductoDto {

    private Long id;
    private String nombre;
    private String descripcion;
    private Double precioVenta;
    private String unidadMedida;
    private Boolean estado;
    private Integer stock;
    private Long categoriaId;
}