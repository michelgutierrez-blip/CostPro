package com.sena.costpro.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.costpro.dtos.UsuarioDto;
import com.sena.costpro.dtos.UsuarioDtoResponse;
import com.sena.costpro.exceptions.ApiErrorResponse;
import com.sena.costpro.services.UsuarioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/usuario")
@RequiredArgsConstructor
@Tag(name = "Usuarios", description = "Operaciones para la gestión de usuarios del sistema CostPro")
public class UsuarioController {

    private final UsuarioService usuarioService;

    @Operation(summary = "Registrar un nuevo usuario", description = """
            Permite registrar un usuario en el sistema CostPro.

            Valida los datos de entrada enviados en el cuerpo de la solicitud,
            crea la cuenta correspondiente y asigna los permisos necesarios.

            En caso de encontrar errores de validación, estos se retornan
            en una única respuesta estructurada.
            """)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Usuario registrado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = UsuarioDtoResponse.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "422", description = "Errores encontrados durante la validación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @SecurityRequirements
    @PostMapping("/registrar")
    public ResponseEntity<UsuarioDtoResponse> guardar(
            @Valid @RequestBody UsuarioDto usuarioDto) {

        UsuarioDtoResponse usuarioGuardado = usuarioService.guardar(usuarioDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(usuarioGuardado);
    }

    @Operation(summary = "Listar todos los usuarios", description = """
            Retorna una colección con todos los usuarios
            registrados en el sistema CostPro.

            Si no existen usuarios registrados, retorna
            una colección vacía.
            """)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Consulta realizada correctamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = UsuarioDtoResponse.class)))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping("/todos")
    public ResponseEntity<List<UsuarioDtoResponse>> listarTodos() {

        return ResponseEntity.ok(usuarioService.listarTodos());
    }

    @Operation(summary = "Actualizar un usuario existente", description = """
            Permite actualizar la información de un usuario registrado
            enviando su identificador y los nuevos datos dentro del objeto JSON.
            """)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuario actualizado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = UsuarioDtoResponse.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada o identificador inválido"),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "422", description = "Errores encontrados durante la validación", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PutMapping("/actualizar")
    public ResponseEntity<UsuarioDtoResponse> update2(
            @Valid @RequestBody UsuarioDto dto) {

        Long id = dto.getId();
        UsuarioDtoResponse usuarioActualizado = usuarioService.actualizar(id, dto);

        return ResponseEntity.ok(usuarioActualizado);
    }

    @Operation(summary = "Eliminar usuario por ID", description = """
            Permite eliminar de forma permanente un usuario del sistema
            mediante su identificador único recibido en la URL.
            """)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuario eliminado correctamente", content = @Content(mediaType = "text/plain", schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Formato del identificador inválido"),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(
            @Parameter(description = "Identificador único del usuario", example = "1", required = true) @PathVariable Long id) {

        usuarioService.eliminar(id);
        return ResponseEntity.ok("Usuario con id :" + id + " Eliminado correctamente");
    }
}
