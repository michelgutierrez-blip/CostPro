package com.sena.costpro.controllers.inventario;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sena.costpro.dtos.inventario.AlertaDto;
import com.sena.costpro.exceptions.ApiErrorResponse;
import com.sena.costpro.services.inventario.AlertaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/alertas")
@RequiredArgsConstructor
@Tag(name = "Alertas", description = "Alertas de stock bajo de insumos")
public class AlertaController {

    private final AlertaService alertaService;

    // ==================================================
    // LISTAR PENDIENTES
    // ==================================================

    @Operation(summary = "Listar alertas pendientes", description = "Retorna las alertas de stock que aún no han sido atendidas.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = AlertaDto.class)))),
            @ApiResponse(responseCode = "401", description = "No autenticado: token ausente, inválido o vencido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos para esta operación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @GetMapping
    public ResponseEntity<List<AlertaDto>> listarPendientes() {
        return ResponseEntity.ok(alertaService.listarPendientes());
    }

    // ==================================================
    // REVISAR STOCK
    // ==================================================

    @Operation(summary = "Revisar stock y generar alertas", description = "Revisa los insumos con stock por debajo del mínimo y genera las alertas correspondientes.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Revisión realizada; retorna las alertas generadas", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = AlertaDto.class)))),
            @ApiResponse(responseCode = "401", description = "No autenticado: token ausente, inválido o vencido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos para esta operación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PostMapping("/revisar")
    public ResponseEntity<List<AlertaDto>> revisarStock() {
        return ResponseEntity.ok(alertaService.revisarStock());
    }

    // ==================================================
    // MARCAR COMO ATENDIDA
    // ==================================================

    @Operation(summary = "Marcar alerta como atendida", description = "Cambia el estado de una alerta a ATENDIDA.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Alerta marcada como atendida", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AlertaDto.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado: token ausente, inválido o vencido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos para esta operación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Alerta no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PutMapping("/{id}/atender")
    public ResponseEntity<AlertaDto> marcarAtendida(
            @Parameter(description = "Identificador de la alerta", example = "1") @PathVariable Long id) {
        return ResponseEntity.ok(alertaService.marcarAtendida(id));
    }
}