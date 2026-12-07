package com.sena.costpro.controllers.ventas;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.costpro.dtos.ventas.VentaDto;
import com.sena.costpro.services.ventas.VentaService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/ventas")
@RequiredArgsConstructor
public class VentaController {

    private final VentaService ventaService;

    @PostMapping
    public ResponseEntity<VentaDto> guardar(@Valid @RequestBody VentaDto ventaDto) {
        return new ResponseEntity<>(ventaService.guardar(ventaDto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<VentaDto>> listarTodos() {
        return ResponseEntity.ok(ventaService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VentaDto> consultarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ventaService.consultarPorId(id));
    }

    @PutMapping("/{id}/anular")
    public ResponseEntity<VentaDto> anular(@PathVariable Long id) {
        return ResponseEntity.ok(ventaService.anular(id));
    }
}