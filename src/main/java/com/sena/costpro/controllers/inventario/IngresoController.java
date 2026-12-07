package com.sena.costpro.controllers.inventario;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.costpro.dtos.inventario.IngresoDto;
import com.sena.costpro.services.inventario.IngresoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/ingresos")
@RequiredArgsConstructor
public class IngresoController {

    private final IngresoService ingresoService;

    @PostMapping
    public ResponseEntity<IngresoDto> guardar(@Valid @RequestBody IngresoDto ingresoDto) {
        return new ResponseEntity<>(ingresoService.guardar(ingresoDto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<IngresoDto>> listarTodos() {
        return ResponseEntity.ok(ingresoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<IngresoDto> consultarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ingresoService.consultarPorId(id));
    }

}