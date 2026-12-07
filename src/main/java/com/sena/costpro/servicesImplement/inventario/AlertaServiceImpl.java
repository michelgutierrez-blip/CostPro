package com.sena.costpro.servicesImplement.inventario;

import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import com.sena.costpro.dtos.inventario.AlertaDto;
import com.sena.costpro.models.inventario.Alerta;
import com.sena.costpro.models.inventario.EstadoAlerta;
import com.sena.costpro.models.inventario.Insumo;
import com.sena.costpro.repositoryes.inventario.AlertaRepository;
import com.sena.costpro.repositoryes.inventario.InsumoRepository;
import com.sena.costpro.services.inventario.AlertaService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AlertaServiceImpl implements AlertaService {

    private final AlertaRepository alertaRepository;
    private final InsumoRepository insumoRepository;

    // Si el stock está en el mínimo o menos Y no hay alerta pendiente, crea una
    @Override
    @Transactional
    public void generarSiStockBajo(Insumo insumo) {
        boolean stockBajo = insumo.getStock() <= insumo.getStockMinimo();
        boolean yaTieneAlerta = alertaRepository
                .existsByInsumo_IdInsumoAndEstado(insumo.getIdInsumo(), EstadoAlerta.PENDIENTE);

        if (stockBajo && !yaTieneAlerta) {
            alertaRepository.save(Alerta.builder()
                    .fecha(LocalDate.now())
                    .mensaje("Stock bajo de " + insumo.getNombreInsumo()
                            + ": quedan " + insumo.getStock()
                            + " (mínimo " + insumo.getStockMinimo() + ")")
                    .estado(EstadoAlerta.PENDIENTE)
                    .insumo(insumo)
                    .build());
        }
    }

    // Recorre los insumos con stock bajo y crea sus alertas
    @Override
    @Transactional
    public List<AlertaDto> revisarStock() {
        insumoRepository.findStockBajo().forEach(this::generarSiStockBajo);
        return listarPendientes();
    }

    @Override
    @Transactional
    public List<AlertaDto> listarPendientes() {
        return alertaRepository.findByEstado(EstadoAlerta.PENDIENTE).stream()
                .map(this::convertirADto)
                .toList();
    }

    @Override
    @Transactional
    public AlertaDto marcarAtendida(Long id) {
        Alerta alerta = alertaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Alerta no encontrada con id: " + id));
        alerta.setEstado(EstadoAlerta.ATENDIDA);
        return convertirADto(alertaRepository.save(alerta));
    }

    private AlertaDto convertirADto(Alerta a) {
        return AlertaDto.builder()
                .idAlerta(a.getIdAlerta())
                .fecha(a.getFecha())
                .mensaje(a.getMensaje())
                .estado(a.getEstado())
                .insumoId(a.getInsumo().getIdInsumo())
                .nombreInsumo(a.getInsumo().getNombreInsumo())
                .build();
    }
}