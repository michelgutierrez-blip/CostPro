package com.sena.costpro.dtos.inventario;

import java.time.LocalDate;
import com.sena.costpro.models.inventario.EstadoAlerta;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AlertaDto {
    private Long idAlerta;
    private LocalDate fecha;
    private String mensaje;
    private EstadoAlerta estado;
    private Long insumoId;
    private String nombreInsumo;
}