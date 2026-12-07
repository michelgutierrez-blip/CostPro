package com.sena.costpro.controllers.productos;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sena.costpro.dtos.productos.CategoriaDto;
import com.sena.costpro.services.productos.CategoriaService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/categorias")
@RequiredArgsConstructor
public class CategoriaController {

    private final CategoriaService categoriaService;

    @PostMapping
    public ResponseEntity<CategoriaDto> guardar(@RequestBody CategoriaDto categoriaDto) {
        return new ResponseEntity<>(categoriaService.guardar(categoriaDto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CategoriaDto>> listarTodos() {
        return ResponseEntity.ok(categoriaService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaDto> consultarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(categoriaService.consultarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaDto> actualizar(
            @PathVariable Long id,
            @RequestBody CategoriaDto categoriaDto) {
        return ResponseEntity.ok(categoriaService.actualizar(id, categoriaDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        categoriaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
