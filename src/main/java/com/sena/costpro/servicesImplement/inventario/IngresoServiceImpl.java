package com.sena.costpro.servicesImplement.inventario;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.costpro.dtos.inventario.DetalleIngresoDto;
import com.sena.costpro.dtos.inventario.IngresoDto;
import com.sena.costpro.models.inventario.DetalleIngreso;
import com.sena.costpro.models.inventario.Ingreso;
import com.sena.costpro.models.inventario.Insumo;
import com.sena.costpro.models.usuarios.Trabajador;
import com.sena.costpro.repositoryes.TrabajadorRepository;
import com.sena.costpro.repositoryes.inventario.DetalleIngresoRepository;
import com.sena.costpro.repositoryes.inventario.IngresoRepository;
import com.sena.costpro.repositoryes.inventario.InsumoRepository;
import com.sena.costpro.services.inventario.IngresoService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class IngresoServiceImpl implements IngresoService {

    private final IngresoRepository ingresoRepository;
    private final DetalleIngresoRepository detalleIngresoRepository;
    private final InsumoRepository insumoRepository;
    private final TrabajadorRepository trabajadorRepository;

    @Override
    @Transactional
    public IngresoDto guardar(IngresoDto ingresoDto) {

        Trabajador trabajador = trabajadorRepository.findById(ingresoDto.getTrabajadorId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Trabajador no encontrado con id: " + ingresoDto.getTrabajadorId()));

        Ingreso ingreso = Ingreso.builder()
                .fecha(ingresoDto.getFecha() != null ? ingresoDto.getFecha() : LocalDate.now())
                .facturaSoporte(ingresoDto.getFacturaSoporte())
                .trabajador(trabajador)
                .build();

        Ingreso ingresoGuardado = ingresoRepository.save(ingreso);

        List<DetalleIngreso> detallesGuardados = new ArrayList<>();

        for (DetalleIngresoDto detalleDto : ingresoDto.getDetalles()) {

            Insumo insumo = insumoRepository.findById(detalleDto.getInsumoId())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Insumo no encontrado con id: " + detalleDto.getInsumoId()));

            if (!Boolean.TRUE.equals(insumo.getActivo())) {
                throw new IllegalArgumentException(
                        "El insumo está inactivo: " + insumo.getNombreInsumo());
            }

            DetalleIngreso detalle = DetalleIngreso.builder()
                    .lote(detalleDto.getLote())
                    .cantidad(detalleDto.getCantidad())
                    .precioUnitario(detalleDto.getPrecioUnitario())
                    .fechaVencimiento(detalleDto.getFechaVencimiento())
                    .ingreso(ingresoGuardado)
                    .insumo(insumo)
                    .build();

            detallesGuardados.add(detalleIngresoRepository.save(detalle));

            // Al llegar mercancía, el stock del insumo sube
            insumo.setStock(insumo.getStock() + detalleDto.getCantidad());
            insumoRepository.save(insumo);
        }

        return convertirADto(ingresoGuardado, detallesGuardados);
    }

    @Override
    @Transactional
    public List<IngresoDto> listarTodos() {

        return ingresoRepository.findAll().stream()
                .map(ingreso -> convertirADto(
                        ingreso,
                        detalleIngresoRepository.findByIngreso_IdIngreso(ingreso.getIdIngreso())))
                .toList();
    }

    @Override
    @Transactional
    public IngresoDto consultarPorId(Long id) {

        Ingreso ingreso = ingresoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Ingreso no encontrado con id: " + id));

        return convertirADto(ingreso, detalleIngresoRepository.findByIngreso_IdIngreso(id));
    }

    // Convierte el ingreso y sus detalles a un solo DTO de respuesta
    private IngresoDto convertirADto(Ingreso ingreso, List<DetalleIngreso> detalles) {

        List<DetalleIngresoDto> detallesDto = detalles.stream()
                .map(detalle -> DetalleIngresoDto.builder()
                        .idDetalle(detalle.getIdDetalle())
                        .insumoId(detalle.getInsumo().getIdInsumo())
                        .nombreInsumo(detalle.getInsumo().getNombreInsumo())
                        .lote(detalle.getLote())
                        .cantidad(detalle.getCantidad())
                        .precioUnitario(detalle.getPrecioUnitario())
                        .fechaVencimiento(detalle.getFechaVencimiento())
                        .build())
                .toList();

        return IngresoDto.builder()
                .idIngreso(ingreso.getIdIngreso())
                .fecha(ingreso.getFecha())
                .facturaSoporte(ingreso.getFacturaSoporte())
                .trabajadorId(ingreso.getTrabajador().getId())
                .detalles(detallesDto)
                .build();
    }

}