package com.sena.costpro.servicesImplement.inventario;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.costpro.dtos.inventario.InsumoDto;
import com.sena.costpro.mappers.inventario.InsumoMapper;
import com.sena.costpro.models.inventario.Insumo;
import com.sena.costpro.repositoryes.inventario.InsumoRepository;
import com.sena.costpro.services.inventario.InsumoService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InsumoServiceImpl implements InsumoService {

    private final InsumoRepository insumoRepository;
    private final InsumoMapper insumoMapper;

    @Override
    @Transactional
    public InsumoDto guardar(InsumoDto insumoDto) {

        if (insumoRepository.existsByNombreInsumoIgnoreCase(insumoDto.getNombreInsumo().trim())) {
            throw new IllegalArgumentException(
                    "Ya existe un insumo con el nombre: " + insumoDto.getNombreInsumo());
        }

        Insumo insumo = insumoMapper.convierteaEntidad(insumoDto);
        insumo.setNombreInsumo(insumo.getNombreInsumo().trim());

        // Valores por defecto cuando no se envían
        if (insumo.getActivo() == null) {
            insumo.setActivo(true);
        }
        if (insumo.getStock() == null) {
            insumo.setStock(0.0);
        }
        if (insumo.getStockMinimo() == null) {
            insumo.setStockMinimo(0.0);
        }

        return insumoMapper.convierteaDto(insumoRepository.save(insumo));
    }

    @Override
    public List<InsumoDto> listarTodos() {

        return insumoRepository.findAll().stream()
                .map(insumoMapper::convierteaDto)
                .toList();
    }

    @Override
    public InsumoDto consultarPorId(Long id) {

        return insumoMapper.convierteaDto(buscarPorId(id));
    }

    @Override
    @Transactional
    public InsumoDto actualizar(Long id, InsumoDto insumoDto) {

        Insumo insumoEncontrado = buscarPorId(id);

        String nuevoNombre = insumoDto.getNombreInsumo().trim();
        if (!nuevoNombre.equalsIgnoreCase(insumoEncontrado.getNombreInsumo())
                && insumoRepository.existsByNombreInsumoIgnoreCase(nuevoNombre)) {
            throw new IllegalArgumentException("Ya existe un insumo con el nombre: " + nuevoNombre);
        }

        insumoEncontrado.setNombreInsumo(nuevoNombre);
        insumoEncontrado.setDescripcion(insumoDto.getDescripcion());
        insumoEncontrado.setUnidadMedida(insumoDto.getUnidadMedida());

        if (insumoDto.getActivo() != null) {
            insumoEncontrado.setActivo(insumoDto.getActivo());
        }
        if (insumoDto.getStockMinimo() != null) {
            insumoEncontrado.setStockMinimo(insumoDto.getStockMinimo());
        }
        if (insumoDto.getStock() != null) {
            insumoEncontrado.setStock(insumoDto.getStock());
        }

        return insumoMapper.convierteaDto(insumoRepository.save(insumoEncontrado));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {

        Insumo insumoEncontrado = buscarPorId(id);

        // Borrado lógico: el insumo puede estar referenciado por recetas o proveedores
        insumoEncontrado.setActivo(false);
        insumoRepository.save(insumoEncontrado);
    }

    private Insumo buscarPorId(Long id) {

        return insumoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Insumo no encontrado con id: " + id));
            
    }

        @Override
    public List<InsumoDto> listarActivos() {

        return insumoRepository.findByActivoTrue().stream()
                .map(insumoMapper::convierteaDto)
                .toList();
    }

        @Override
    public List<InsumoDto> listarStockBajo() {

        return insumoRepository.findStockBajo().stream()
                .map(insumoMapper::convierteaDto)
                .toList();
    }

        @Override
    public List<InsumoDto> buscarPorNombre(String nombre) {

        return insumoRepository.findByNombreInsumoContainingIgnoreCase(nombre.trim()).stream()
                .map(insumoMapper::convierteaDto)
                .toList();
    }

}