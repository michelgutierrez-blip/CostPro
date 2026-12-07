package com.sena.costpro.dtos.proveedor;

import java.time.LocalDate;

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
public class ProveedorInsumoDto {

    private Long idProveedorInsumo;

    @NotNull(message = "El proveedor es obligatorio")
    private Long proveedorId;

    @NotNull(message = "El insumo es obligatorio")
    private Long insumoId;

    // Solo se llenan en las respuestas
    private String nombreProveedor;
    private String nombreInsumo;

    @NotNull(message = "El precio de compra es obligatorio")
    @Positive(message = "El precio de compra debe ser mayor que cero")
    private Double precioCompra;

    // Lo pone el servicio automáticamente con la fecha de hoy
    private LocalDate fechaActualizacion;

    private Boolean estado;

}