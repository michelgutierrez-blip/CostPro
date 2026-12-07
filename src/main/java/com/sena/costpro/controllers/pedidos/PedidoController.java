package com.sena.costpro.controllers.pedidos;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sena.costpro.dtos.pedidos.PedidoDto;
import com.sena.costpro.services.pedidos.PedidoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;

    @PostMapping
    public ResponseEntity<PedidoDto> guardar(@RequestBody PedidoDto pedidoDto) {
        return new ResponseEntity<>(pedidoService.guardar(pedidoDto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<PedidoDto>> listarTodos() {
        return ResponseEntity.ok(pedidoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoDto> consultarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoService.consultarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PedidoDto> actualizar(
            @PathVariable Long id,
            @RequestBody PedidoDto pedidoDto) {
        return ResponseEntity.ok(pedidoService.actualizar(id, pedidoDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        pedidoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}