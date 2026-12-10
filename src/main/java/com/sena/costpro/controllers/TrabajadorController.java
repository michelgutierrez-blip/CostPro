package com.sena.costpro.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sena.costpro.dtos.TrabajadorDto;
import com.sena.costpro.exceptions.ApiErrorResponse;
import com.sena.costpro.services.TrabajadorService;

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
@RequestMapping("/api/trabajadores")
@RequiredArgsConstructor
@Tag(name = "Trabajadores", description = "Gestión de trabajadores del sistema. Solo ROLE_ADMIN.")
public class TrabajadorController {

    private final TrabajadorService trabajadorService;

    // ==================================================
    // REGISTRAR
    // ==================================================

    @Operation(summary = "Registrar trabajador", description = "Crea un nuevo trabajador a partir de los datos enviados.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Trabajador registrado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = TrabajadorDto.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado: token ausente, inválido o vencido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos para esta operación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "El documento o el nombre de usuario ya existen", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PostMapping("/registrar")
    public ResponseEntity<TrabajadorDto> guardar(@RequestBody TrabajadorDto trabajadorDto) {
        return new ResponseEntity<>(trabajadorService.guardar(trabajadorDto), HttpStatus.CREATED);
    }

    // ==================================================
    // LISTAR
    // ==================================================

    @Operation(summary = "Listar trabajadores", description = "Retorna todos los trabajadores registrados.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = TrabajadorDto.class)))),
            @ApiResponse(responseCode = "401", description = "No autenticado: token ausente, inválido o vencido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos para esta operación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @GetMapping("/listar")
    public ResponseEntity<List<TrabajadorDto>> listarTodos() {
        return ResponseEntity.ok(trabajadorService.listarTodos());
    }

    // ==================================================
    // CONSULTAR POR ID
    // ==================================================

    @Operation(summary = "Consultar trabajador por ID", description = "Retorna un trabajador a partir de su identificador.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Trabajador encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = TrabajadorDto.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado: token ausente, inválido o vencido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos para esta operación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Trabajador no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @GetMapping("/consultar/{id}")
    public ResponseEntity<TrabajadorDto> consultarPorId(
            @Parameter(description = "Identificador del trabajador", example = "1") @PathVariable Long id) {
        return ResponseEntity.ok(trabajadorService.consultarPorId(id));
    }

    // ==================================================
    // ACTUALIZAR
    // ==================================================

    @Operation(summary = "Actualizar trabajador", description = "Modifica los datos de un trabajador existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Trabajador actualizado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = TrabajadorDto.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado: token ausente, inválido o vencido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos para esta operación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Trabajador no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PutMapping("/actualizar/{id}")
    public ResponseEntity<TrabajadorDto> actualizar(
            @Parameter(description = "Identificador del trabajador", example = "1") @PathVariable Long id,
            @RequestBody TrabajadorDto trabajadorDto) {
        return ResponseEntity.ok(trabajadorService.actualizar(id, trabajadorDto));
    }

    // ==================================================
    // ELIMINAR
    // ==================================================

    @Operation(summary = "Eliminar trabajador", description = "Elimina un trabajador a partir de su identificador.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Trabajador eliminado correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado: token ausente, inválido o vencido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos para esta operación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Trabajador no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "Identificador del trabajador", example = "1") @PathVariable Long id) {
        trabajadorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}