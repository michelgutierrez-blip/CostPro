package com.sena.costpro.controllers.proveedor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sena.costpro.dtos.proveedor.ProveedorInsumoDto;
import com.sena.costpro.exceptions.ApiErrorResponse;
import com.sena.costpro.services.proveedor.ProveedorInsumoService;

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
@RequestMapping("/api/proveedor-insumos")
@RequiredArgsConstructor
@Tag(name = "Proveedor-Insumos", description = "Insumos que vende cada proveedor y su precio de compra")
public class ProveedorInsumoController {

    private final ProveedorInsumoService proveedorInsumoService;

    // ==================================================
    // ASOCIAR INSUMO A PROVEEDOR
    // ==================================================

    @Operation(summary = "Asociar insumo a proveedor", description = "Asocia un insumo a un proveedor con su precio de compra.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Asociación creada correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProveedorInsumoDto.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado: token ausente, inválido o vencido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos para esta operación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Proveedor o insumo no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "El proveedor ya tiene asociado ese insumo", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PostMapping
    public ResponseEntity<ProveedorInsumoDto> guardar(@Valid @RequestBody ProveedorInsumoDto dto) {
        return new ResponseEntity<>(proveedorInsumoService.guardar(dto), HttpStatus.CREATED);
    }

    // ==================================================
    // LISTAR
    // ==================================================

    @Operation(summary = "Listar asociaciones proveedor-insumo", description = "Retorna todas las asociaciones entre proveedores e insumos.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProveedorInsumoDto.class)))),
            @ApiResponse(responseCode = "401", description = "No autenticado: token ausente, inválido o vencido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos para esta operación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @GetMapping
    public ResponseEntity<List<ProveedorInsumoDto>> listarTodos() {
        return ResponseEntity.ok(proveedorInsumoService.listarTodos());
    }

    @Operation(summary = "Listar insumos de un proveedor", description = "Retorna los insumos que vende un proveedor, con su precio de compra.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProveedorInsumoDto.class)))),
            @ApiResponse(responseCode = "401", description = "No autenticado: token ausente, inválido o vencido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos para esta operación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Proveedor no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @GetMapping("/proveedor/{proveedorId}")
    public ResponseEntity<List<ProveedorInsumoDto>> listarPorProveedor(
            @Parameter(description = "Identificador del proveedor", example = "1") @PathVariable Long proveedorId) {
        return ResponseEntity.ok(proveedorInsumoService.listarPorProveedor(proveedorId));
    }

    @Operation(summary = "Listar proveedores de un insumo", description = "Retorna los proveedores que venden un insumo, útil para comparar precios.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProveedorInsumoDto.class)))),
            @ApiResponse(responseCode = "401", description = "No autenticado: token ausente, inválido o vencido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos para esta operación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Insumo no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @GetMapping("/insumo/{insumoId}")
    public ResponseEntity<List<ProveedorInsumoDto>> listarPorInsumo(
            @Parameter(description = "Identificador del insumo", example = "1") @PathVariable Long insumoId) {
        return ResponseEntity.ok(proveedorInsumoService.listarPorInsumo(insumoId));
    }

    // ==================================================
    // CONSULTAR POR ID
    // ==================================================

    @Operation(summary = "Consultar asociación por ID", description = "Retorna una asociación proveedor-insumo a partir de su identificador.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Asociación encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProveedorInsumoDto.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado: token ausente, inválido o vencido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos para esta operación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Asociación no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<ProveedorInsumoDto> consultarPorId(
            @Parameter(description = "Identificador de la asociación", example = "1") @PathVariable Long id) {
        return ResponseEntity.ok(proveedorInsumoService.consultarPorId(id));
    }

    // ==================================================
    // ACTUALIZAR PRECIO
    // ==================================================

    @Operation(summary = "Actualizar precio de compra", description = "Cambia el precio de compra de un insumo asociado a un proveedor.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Precio actualizado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProveedorInsumoDto.class))),
            @ApiResponse(responseCode = "400", description = "Precio inválido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado: token ausente, inválido o vencido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos para esta operación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Asociación no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PatchMapping("/{id}/precio")
    public ResponseEntity<ProveedorInsumoDto> actualizarPrecio(
            @Parameter(description = "Identificador de la asociación", example = "1") @PathVariable Long id,
            @Parameter(description = "Nuevo precio de compra", example = "2500") @RequestParam Double precioCompra) {
        return ResponseEntity.ok(proveedorInsumoService.actualizarPrecio(id, precioCompra));
    }

    // ==================================================
    // ELIMINAR (BORRADO LÓGICO)
    // ==================================================

    @Operation(summary = "Eliminar asociación", description = "Realiza un borrado lógico: la asociación queda con estado inactivo.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Asociación desactivada correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado: token ausente, inválido o vencido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos para esta operación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Asociación no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "Identificador de la asociación", example = "1") @PathVariable Long id) {
        proveedorInsumoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}