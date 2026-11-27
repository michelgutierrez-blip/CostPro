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
import com.sena.costpro.services.UsuarioService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/usuario")
@RequiredArgsConstructor
public class UsuarioController {
    private final UsuarioService usuarioService;

    // Registrar usuario
    @PostMapping("/registrar")
    public ResponseEntity<UsuarioDtoResponse> guardar(@RequestBody UsuarioDto usuarioDto) {
        UsuarioDtoResponse usuarioGuardado = usuarioService.guardar(usuarioDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(usuarioGuardado);
    }

    @PostMapping("/todos")
public ResponseEntity<List<UsuarioDtoResponse>> listarTodos() {
    return ResponseEntity.ok(usuarioService.listarTodos());
}

    @PutMapping("/actualizar")
    public ResponseEntity<UsuarioDtoResponse> update2(
            @RequestBody UsuarioDto dto) {
        Long id = dto.getId();
        UsuarioDtoResponse usuarioActualizado = usuarioService.actualizar(
                id, dto);

        return ResponseEntity.ok(usuarioActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) {
        usuarioService.eliminar(id);
        return ResponseEntity.ok("Usuario con id :" + id + " Eliminado correctamente");
    }
}
