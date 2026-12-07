package com.sena.costpro.dtos.ventas;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetalleVentaDto {

    private Long idDetalleVenta;

    @NotNull(message = "El producto es obligatorio")
    private Long productoId;

    // Solo se llena en las respuestas
    private String nombreProducto;

    @NotNull(message = "La cantidad es obligatoria")
    @Positive(message = "La cantidad debe ser mayor que cero")
    private Integer cantidad;

    // Solo respuesta: los calcula el sistema a partir del producto
    private Double precioUnitario;
    private Double subtotal;
}