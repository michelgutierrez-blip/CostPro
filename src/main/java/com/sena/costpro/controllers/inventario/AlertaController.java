package com.sena.costpro.controllers.inventario;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.sena.costpro.dtos.inventario.AlertaDto;
import com.sena.costpro.services.inventario.AlertaService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/alertas")
@RequiredArgsConstructor
public class AlertaController {

    private final AlertaService alertaService;

    @GetMapping
    public ResponseEntity<List<AlertaDto>> listarPendientes() {
        return ResponseEntity.ok(alertaService.listarPendientes());
    }

    @PostMapping("/revisar")
    public ResponseEntity<List<AlertaDto>> revisarStock() {
        return ResponseEntity.ok(alertaService.revisarStock());
    }

    @PutMapping("/{id}/atender")
    public ResponseEntity<AlertaDto> marcarAtendida(@PathVariable Long id) {
        return ResponseEntity.ok(alertaService.marcarAtendida(id));
    }
}