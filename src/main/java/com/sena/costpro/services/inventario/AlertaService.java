package com.sena.costpro.services.inventario;

import java.util.List;
import com.sena.costpro.dtos.inventario.AlertaDto;
import com.sena.costpro.models.inventario.Insumo;

public interface AlertaService {
    void generarSiStockBajo(Insumo insumo);   // crea la alerta de UN insumo
    List<AlertaDto> revisarStock();           // revisa TODOS los insumos
    List<AlertaDto> listarPendientes();
    AlertaDto marcarAtendida(Long id);
}