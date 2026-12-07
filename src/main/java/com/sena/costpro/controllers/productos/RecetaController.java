package com.sena.costpro.controllers.productos;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sena.costpro.dtos.productos.RecetaDto;
import com.sena.costpro.services.productos.RecetaService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/recetas")
@RequiredArgsConstructor
public class RecetaController {

    private final RecetaService recetaService;

    @PostMapping
    public ResponseEntity<RecetaDto> guardar(@RequestBody RecetaDto recetaDto) {
        return new ResponseEntity<>(recetaService.guardar(recetaDto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<RecetaDto>> listarTodos() {
        return ResponseEntity.ok(recetaService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RecetaDto> consultarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(recetaService.consultarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RecetaDto> actualizar(
            @PathVariable Long id,
            @RequestBody RecetaDto recetaDto) {
        return ResponseEntity.ok(recetaService.actualizar(id, recetaDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        recetaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
