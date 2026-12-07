package com.sena.costpro.dtos.inventario;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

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
public class DetalleIngresoDto {

    private Long idDetalle;

    @NotNull(message = "El insumo es obligatorio")
    private Long insumoId;

    // Solo se llena en las respuestas; al enviar un ingreso se ignora
    private String nombreInsumo;

    @Size(max = 50, message = "El lote no puede superar 50 caracteres")
    private String lote;

    @NotNull(message = "La cantidad es obligatoria")
    @Positive(message = "La cantidad debe ser mayor que cero")
    private Double cantidad;

    @NotNull(message = "El precio unitario es obligatorio")
    @PositiveOrZero(message = "El precio unitario no puede ser negativo")
    private Double precioUnitario;

    private LocalDate fechaVencimiento;

}