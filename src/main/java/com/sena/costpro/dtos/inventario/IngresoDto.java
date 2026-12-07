package com.sena.costpro.dtos.inventario;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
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
public class IngresoDto {

    private Long idIngreso;

    // Si no se envía, se usa la fecha de hoy
    private LocalDate fecha;

    @Size(max = 100, message = "La factura de soporte no puede superar 100 caracteres")
    private String facturaSoporte;

    @NotNull(message = "El trabajador es obligatorio")
    private Long trabajadorId;

    @NotEmpty(message = "El ingreso debe tener al menos un detalle")
    @Valid
    private List<DetalleIngresoDto> detalles;

}