package com.sena.costpro.controllers.inventario;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sena.costpro.dtos.inventario.IngresoDto;
import com.sena.costpro.exceptions.ApiErrorResponse;
import com.sena.costpro.services.inventario.IngresoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/ingresos")
@RequiredArgsConstructor
@Tag(name = "Ingresos", description = "Registro de ingresos de insumos al inventario")
public class IngresoController {

    private final IngresoService ingresoService;

    // ==================================================
    // REGISTRAR
    // ==================================================

    @Operation(summary = "Registrar ingreso", description = "Registra un ingreso de insumos al inventario con sus detalles.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Ingreso registrado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = IngresoDto.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado: token ausente, inválido o vencido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos para esta operación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Insumo o trabajador no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PostMapping
    public ResponseEntity<IngresoDto> guardar(@Valid @RequestBody IngresoDto ingresoDto) {
        return new ResponseEntity<>(ingresoService.guardar(ingresoDto), HttpStatus.CREATED);
    }

    // ==================================================
    // LISTAR
    // ==================================================

    @Operation(summary = "Listar ingresos", description = "Retorna todos los ingresos registrados.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = IngresoDto.class)))),
            @ApiResponse(responseCode = "401", description = "No autenticado: token ausente, inválido o vencido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos para esta operación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @GetMapping
    public ResponseEntity<List<IngresoDto>> listarTodos() {
        return ResponseEntity.ok(ingresoService.listarTodos());
    }

    // ==================================================
    // CONSULTAR POR ID
    // ==================================================

    @Operation(summary = "Consultar ingreso por ID", description = "Retorna un ingreso a partir de su identificador.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ingreso encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = IngresoDto.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado: token ausente, inválido o vencido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos para esta operación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Ingreso no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<IngresoDto> consultarPorId(
            @Parameter(description = "Identificador del ingreso", example = "1") @PathVariable Long id) {
        return ResponseEntity.ok(ingresoService.consultarPorId(id));
    }
}