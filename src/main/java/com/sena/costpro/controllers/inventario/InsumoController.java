package com.sena.costpro.controllers.inventario;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sena.costpro.dtos.inventario.InsumoDto;
import com.sena.costpro.services.inventario.InsumoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/insumos")
@RequiredArgsConstructor
public class InsumoController {

    private final InsumoService insumoService;

    @PostMapping
    public ResponseEntity<InsumoDto> guardar(@Valid @RequestBody InsumoDto insumoDto) {
        return new ResponseEntity<>(insumoService.guardar(insumoDto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<InsumoDto>> listarTodos() {
        return ResponseEntity.ok(insumoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InsumoDto> consultarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(insumoService.consultarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InsumoDto> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody InsumoDto insumoDto) {
        return ResponseEntity.ok(insumoService.actualizar(id, insumoDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        insumoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

        @GetMapping("/activos")
    public ResponseEntity<List<InsumoDto>> listarActivos() {
        return ResponseEntity.ok(insumoService.listarActivos());
    }

        @GetMapping("/stock-bajo")
    public ResponseEntity<List<InsumoDto>> listarStockBajo() {
        return ResponseEntity.ok(insumoService.listarStockBajo());
    }

        @GetMapping("/buscar")
    public ResponseEntity<List<InsumoDto>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(insumoService.buscarPorNombre(nombre));
    }
}