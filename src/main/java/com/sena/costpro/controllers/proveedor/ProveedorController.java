package com.sena.costpro.controllers.proveedor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sena.costpro.dtos.proveedor.ProveedorDto;
import com.sena.costpro.services.proveedor.ProveedorService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/proveedores")
@RequiredArgsConstructor
public class ProveedorController {

    private final ProveedorService proveedorService;

    @PostMapping
    public ResponseEntity<ProveedorDto> guardar(@Valid @RequestBody ProveedorDto proveedorDto) {
        return new ResponseEntity<>(proveedorService.guardar(proveedorDto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ProveedorDto>> listarTodos() {
        return ResponseEntity.ok(proveedorService.listarTodos());
    }

    @GetMapping("/activos")
    public ResponseEntity<List<ProveedorDto>> listarActivos() {
        return ResponseEntity.ok(proveedorService.listarActivos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProveedorDto> consultarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(proveedorService.consultarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProveedorDto> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ProveedorDto proveedorDto) {
        return ResponseEntity.ok(proveedorService.actualizar(id, proveedorDto));
    }

    // Borrado lógico: pone estado = false
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        proveedorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

}