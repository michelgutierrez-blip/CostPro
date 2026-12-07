package com.sena.costpro.dtos.pedidos;

import java.time.LocalDate;
import java.util.List;

import com.sena.costpro.models.pedidos.EstadoPedido;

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
public class PedidoDto {

    private Long id;
    private Long clienteId;
    private Long trabajadorId;
    private LocalDate fechaPedido;
    private LocalDate fechaRequerida;
    private EstadoPedido estado;
    private String observacion;
    private String motivoRechazo;
    private LocalDate fechaRespuesta;
    private List<DetallePedidoDto> detalles;
}