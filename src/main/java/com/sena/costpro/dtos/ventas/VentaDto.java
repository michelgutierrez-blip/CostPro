package com.sena.costpro.dtos.ventas;

import java.time.LocalDate;
import java.util.List;

import com.sena.costpro.models.ventas.EstadoVenta;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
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
public class VentaDto {

    private Long idVenta;

    // Si no se envía, se usa la fecha de hoy
    private LocalDate fecha;

    // Solo respuesta
    private String nombreCliente;

    // Solo respuesta: los calcula el sistema
    private Double totalVenta;
    private EstadoVenta estado;

    @NotEmpty(message = "La venta debe tener al menos un detalle")
    @Valid
    private List<DetalleVentaDto> detalles;

    private Long clienteId;
    private Long trabajadorId;
}