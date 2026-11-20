package com.sena.costpro.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.costpro.dtos.UsuarioDto;
import com.sena.costpro.services.UsuarioService;

import lombok.RequiredArgsConstructor;

@RestController 
@RequestMapping ("/api/usuario")
@RequiredArgsConstructor 
public class UsuarioController {
    private final UsuarioService usuarioService;

    // Registrar usuario 
    @PostMapping("/registrar")
    public  ResponseEntity<UsuarioDto> guardar(@RequestBody UsuarioDto usuarioDto) {
        UsuarioDto usuarioGuardado = usuarioService.guardar(usuarioDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(usuarioGuardado);
    }
}
