package com.sena.costpro.servicesImplement.proveedor;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.costpro.dtos.proveedor.ProveedorInsumoDto;
import com.sena.costpro.models.inventario.Insumo;
import com.sena.costpro.models.proveedor.Proveedor;
import com.sena.costpro.models.proveedor.ProveedorInsumo;
import com.sena.costpro.repositoryes.inventario.InsumoRepository;
import com.sena.costpro.repositoryes.proveedor.ProveedorInsumoRepository;
import com.sena.costpro.repositoryes.proveedor.ProveedorRepository;
import com.sena.costpro.services.proveedor.ProveedorInsumoService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProveedorInsumoServiceImpl implements ProveedorInsumoService {

    private final ProveedorInsumoRepository proveedorInsumoRepository;
    private final ProveedorRepository proveedorRepository;
    private final InsumoRepository insumoRepository;

    @Override
    @Transactional
    public ProveedorInsumoDto guardar(ProveedorInsumoDto dto) {

        Proveedor proveedor = proveedorRepository.findById(dto.getProveedorId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Proveedor no encontrado con id: " + dto.getProveedorId()));

        if (!Boolean.TRUE.equals(proveedor.getEstado())) {
            throw new IllegalArgumentException("El proveedor está inactivo: " + proveedor.getNombre());
        }

        Insumo insumo = insumoRepository.findById(dto.getInsumoId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Insumo no encontrado con id: " + dto.getInsumoId()));

        if (!Boolean.TRUE.equals(insumo.getActivo())) {
            throw new IllegalArgumentException("El insumo está inactivo: " + insumo.getNombreInsumo());
        }

        if (proveedorInsumoRepository.existsByProveedor_IdProveedorAndInsumo_IdInsumo(
                dto.getProveedorId(), dto.getInsumoId())) {
            throw new IllegalArgumentException(
                    "Este proveedor ya tiene asociado ese insumo. Usa actualizar precio.");
        }

        ProveedorInsumo proveedorInsumo = ProveedorInsumo.builder()
                .precioCompra(dto.getPrecioCompra())
                .fechaActualizacion(LocalDate.now())
                .proveedor(proveedor)
                .insumo(insumo)
                .build();

        return convertirADto(proveedorInsumoRepository.save(proveedorInsumo));
    }

    @Override
    @Transactional
    public List<ProveedorInsumoDto> listarTodos() {

        return proveedorInsumoRepository.findAll().stream()
                .map(this::convertirADto)
                .toList();
    }

    @Override
    @Transactional
    public List<ProveedorInsumoDto> listarPorProveedor(Long proveedorId) {

        if (!proveedorRepository.existsById(proveedorId)) {
            throw new EntityNotFoundException("Proveedor no encontrado con id: " + proveedorId);
        }

        return proveedorInsumoRepository.findByProveedor_IdProveedor(proveedorId).stream()
                .map(this::convertirADto)
                .toList();
    }

    @Override
    @Transactional
    public List<ProveedorInsumoDto> listarPorInsumo(Long insumoId) {

        if (!insumoRepository.existsById(insumoId)) {
            throw new EntityNotFoundException("Insumo no encontrado con id: " + insumoId);
        }

        return proveedorInsumoRepository.findByInsumo_IdInsumo(insumoId).stream()
                .map(this::convertirADto)
                .toList();
    }

    @Override
    @Transactional
    public ProveedorInsumoDto consultarPorId(Long id) {

        return convertirADto(buscarPorId(id));
    }

    @Override
    @Transactional
    public ProveedorInsumoDto actualizarPrecio(Long id, Double precioCompra) {

        if (precioCompra == null || precioCompra <= 0) {
            throw new IllegalArgumentException("El precio de compra debe ser mayor que cero");
        }

        ProveedorInsumo proveedorInsumo = buscarPorId(id);
        proveedorInsumo.setPrecioCompra(precioCompra);
        proveedorInsumo.setFechaActualizacion(LocalDate.now());

        return convertirADto(proveedorInsumoRepository.save(proveedorInsumo));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {

        ProveedorInsumo proveedorInsumo = buscarPorId(id);

        // Borrado lógico
        proveedorInsumo.setEstado(false);
        proveedorInsumoRepository.save(proveedorInsumo);
    }

    private ProveedorInsumo buscarPorId(Long id) {

        return proveedorInsumoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Asociación proveedor-insumo no encontrada con id: " + id));
    }

    // Arma el DTO de respuesta con los nombres del proveedor y del insumo
    private ProveedorInsumoDto convertirADto(ProveedorInsumo proveedorInsumo) {

        return ProveedorInsumoDto.builder()
                .idProveedorInsumo(proveedorInsumo.getIdProveedorInsumo())
                .proveedorId(proveedorInsumo.getProveedor().getIdProveedor())
                .nombreProveedor(proveedorInsumo.getProveedor().getNombre())
                .insumoId(proveedorInsumo.getInsumo().getIdInsumo())
                .nombreInsumo(proveedorInsumo.getInsumo().getNombreInsumo())
                .precioCompra(proveedorInsumo.getPrecioCompra())
                .fechaActualizacion(proveedorInsumo.getFechaActualizacion())
                .estado(proveedorInsumo.getEstado())
                .build();
    }

}