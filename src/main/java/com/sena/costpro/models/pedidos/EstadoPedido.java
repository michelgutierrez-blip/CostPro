package com.sena.costpro.models.pedidos;

public enum EstadoPedido {
    PENDIENTE,   // el cliente lo acaba de hacer
    APROBADO,    // el trabajador lo aceptó
    RECHAZADO,   // el trabajador lo rechazó (lleva motivo)
    CANCELADO    // el cliente lo canceló antes de que respondieran
}
