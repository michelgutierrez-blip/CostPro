package com.sena.costpro.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sena.costpro.dtos.ClienteDto;
import com.sena.costpro.exceptions.ApiErrorResponse;
import com.sena.costpro.services.ClienteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
@Tag(name = "Clientes", description = "Gestión de clientes del sistema")
public class ClienteController {

    private final ClienteService clienteService;

    // ==================================================
    // REGISTRAR (RUTA PÚBLICA)
    // ==================================================

    @Operation(summary = "Registrar cliente", description = """
            Registra un nuevo cliente. Esta ruta es pública: no requiere token.
            Al guardarlo se crean sus credenciales de acceso y se le asigna ROLE_CLIENTE.
            """)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Cliente registrado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ClienteDto.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "El documento o el nombre de usuario ya existen", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @SecurityRequirements
    @PostMapping("/crear")
    public ResponseEntity<ClienteDto> guardar(@RequestBody ClienteDto clienteDto) {
        return new ResponseEntity<>(clienteService.guardar(clienteDto), HttpStatus.CREATED);
    }

    // ==================================================
    // LISTAR
    // ==================================================

    @Operation(summary = "Listar clientes", description = "Retorna todos los clientes registrados.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ClienteDto.class)))),
            @ApiResponse(responseCode = "401", description = "No autenticado: token ausente, inválido o vencido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos para esta operación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @GetMapping
    public ResponseEntity<List<ClienteDto>> listarTodos() {
        return ResponseEntity.ok(clienteService.listarTodos());
    }

    // ==================================================
    // CONSULTAR POR ID
    // ==================================================

    @Operation(summary = "Consultar cliente por ID", description = "Retorna un cliente a partir de su identificador.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ClienteDto.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado: token ausente, inválido o vencido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos para esta operación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<ClienteDto> consultarPorId(
            @Parameter(description = "Identificador del cliente", example = "1") @PathVariable Long id) {
        return ResponseEntity.ok(clienteService.consultarPorId(id));
    }

    // ==================================================
    // ACTUALIZAR
    // ==================================================

    @Operation(summary = "Actualizar cliente", description = "Modifica los datos de un cliente existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente actualizado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ClienteDto.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado: token ausente, inválido o vencido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos para esta operación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PutMapping("/{id}")
    public ResponseEntity<ClienteDto> actualizar(
            @Parameter(description = "Identificador del cliente", example = "1") @PathVariable Long id,
            @RequestBody ClienteDto clienteDto) {
        return ResponseEntity.ok(clienteService.actualizar(id, clienteDto));
    }

    // ==================================================
    // ELIMINAR
    // ==================================================

    @Operation(summary = "Eliminar cliente", description = "Elimina un cliente a partir de su identificador. Solo ROLE_ADMIN.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Cliente eliminado correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado: token ausente, inválido o vencido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos para esta operación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "Identificador del cliente", example = "1") @PathVariable Long id) {
        clienteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}