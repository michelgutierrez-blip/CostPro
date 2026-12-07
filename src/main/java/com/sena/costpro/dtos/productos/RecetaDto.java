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
public class RecetaDto {

    private Long id;
    private Long productoId;
    private Double cantidadPorUnidad;
    private Long insumoId;
}
