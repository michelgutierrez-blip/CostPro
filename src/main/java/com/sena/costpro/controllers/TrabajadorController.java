package com.sena.costpro.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sena.costpro.dtos.TrabajadorDto;
import com.sena.costpro.services.TrabajadorService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/trabajadores")
@RequiredArgsConstructor
public class TrabajadorController {

    private final TrabajadorService trabajadorService;

    @PostMapping("/registrar")
    public ResponseEntity<TrabajadorDto> guardar(@RequestBody TrabajadorDto trabajadorDto) {
        return new ResponseEntity<>(trabajadorService.guardar(trabajadorDto), HttpStatus.CREATED);
    }

    @GetMapping("/listar")
    public ResponseEntity<List<TrabajadorDto>> listarTodos() {
        return ResponseEntity.ok(trabajadorService.listarTodos());
    }

    @GetMapping("/consultar/{id}")
    public ResponseEntity<TrabajadorDto> consultarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(trabajadorService.consultarPorId(id));
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<TrabajadorDto> actualizar(
            @PathVariable Long id,
            @RequestBody TrabajadorDto trabajadorDto) {
        return ResponseEntity.ok(trabajadorService.actualizar(id, trabajadorDto));
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        trabajadorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
