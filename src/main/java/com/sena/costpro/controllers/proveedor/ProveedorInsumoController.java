package com.sena.costpro.controllers.proveedor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sena.costpro.dtos.proveedor.ProveedorInsumoDto;
import com.sena.costpro.services.proveedor.ProveedorInsumoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/proveedor-insumos")
@RequiredArgsConstructor
public class ProveedorInsumoController {

    private final ProveedorInsumoService proveedorInsumoService;

    // Asociar un insumo a un proveedor con su precio de compra
    @PostMapping
    public ResponseEntity<ProveedorInsumoDto> guardar(@Valid @RequestBody ProveedorInsumoDto dto) {
        return new ResponseEntity<>(proveedorInsumoService.guardar(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ProveedorInsumoDto>> listarTodos() {
        return ResponseEntity.ok(proveedorInsumoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProveedorInsumoDto> consultarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(proveedorInsumoService.consultarPorId(id));
    }

    // Insumos que vende un proveedor
    @GetMapping("/proveedor/{proveedorId}")
    public ResponseEntity<List<ProveedorInsumoDto>> listarPorProveedor(@PathVariable Long proveedorId) {
        return ResponseEntity.ok(proveedorInsumoService.listarPorProveedor(proveedorId));
    }

    // Proveedores que venden un insumo (para comparar precios)
    @GetMapping("/insumo/{insumoId}")
    public ResponseEntity<List<ProveedorInsumoDto>> listarPorInsumo(@PathVariable Long insumoId) {
        return ResponseEntity.ok(proveedorInsumoService.listarPorInsumo(insumoId));
    }

    // Cambiar el precio de compra: PATCH /proveedor-insumos/{id}/precio?precioCompra=2500
    @PatchMapping("/{id}/precio")
    public ResponseEntity<ProveedorInsumoDto> actualizarPrecio(
            @PathVariable Long id,
            @RequestParam Double precioCompra) {
        return ResponseEntity.ok(proveedorInsumoService.actualizarPrecio(id, precioCompra));
    }

    // Borrado lógico: pone estado = false
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        proveedorInsumoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

}