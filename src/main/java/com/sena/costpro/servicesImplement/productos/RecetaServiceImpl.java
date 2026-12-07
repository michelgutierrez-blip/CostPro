package com.sena.costpro.servicesImplement.productos;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.costpro.dtos.productos.RecetaDto;
import com.sena.costpro.mappers.productos.RecetaMapper;
import com.sena.costpro.models.productos.Producto;
import com.sena.costpro.models.productos.Receta;
import com.sena.costpro.repositoryes.productos.ProductoRepository;
import com.sena.costpro.repositoryes.productos.RecetaRepository;
import com.sena.costpro.services.productos.RecetaService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import com.sena.costpro.models.inventario.Insumo;
import com.sena.costpro.repositoryes.inventario.InsumoRepository;

@Service
@RequiredArgsConstructor
public class RecetaServiceImpl implements RecetaService {

    private final RecetaRepository recetaRepository;
    private final ProductoRepository productoRepository;
    private final RecetaMapper recetaMapper;
    private final InsumoRepository insumoRepository;

    @Override
    @Transactional
    public RecetaDto guardar(RecetaDto recetaDto) {
        validarCantidad(recetaDto.getCantidadPorUnidad());

        Receta receta = recetaMapper.convierteaEntidad(recetaDto);
        receta.setId(null);
        receta.setProducto(buscarProducto(recetaDto.getProductoId()));
        receta.setInsumo(buscarInsumo(recetaDto.getInsumoId()));


        Receta recetaGuardada = recetaRepository.save(receta);
        return recetaMapper.convierteaDto(recetaGuardada);
    }

    @Override
    @Transactional
    public List<RecetaDto> listarTodos() {
        return recetaRepository.findAll().stream()
                .map(recetaMapper::convierteaDto)
                .toList();
    }

    @Override
    @Transactional
    public RecetaDto consultarPorId(Long id) {
        Receta receta = recetaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Receta no encontrada con id: " + id));

        return recetaMapper.convierteaDto(receta);
    }

    @Override
    @Transactional
    public RecetaDto actualizar(Long id, RecetaDto recetaDto) {
        validarCantidad(recetaDto.getCantidadPorUnidad());

        Receta recetaEncontrada = recetaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Receta no encontrada con id: " + id));

        recetaEncontrada.setCantidadPorUnidad(recetaDto.getCantidadPorUnidad());

        if (recetaDto.getProductoId() != null) {
            recetaEncontrada.setProducto(buscarProducto(recetaDto.getProductoId()));
        }

        if (recetaDto.getInsumoId() != null) {
    recetaEncontrada.setInsumo(buscarInsumo(recetaDto.getInsumoId()));
}

        Receta recetaActualizada = recetaRepository.save(recetaEncontrada);
        return recetaMapper.convierteaDto(recetaActualizada);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Receta receta = recetaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Receta no encontrada con id: " + id));

        recetaRepository.delete(receta);
    }

    private Producto buscarProducto(Long productoId) {
        if (productoId == null) {
            throw new IllegalArgumentException("El producto es obligatorio.");
        }

        return productoRepository.findById(productoId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Producto no encontrado con id: " + productoId));
    }

    private Insumo buscarInsumo(Long insumoId) {
    if (insumoId == null) {
        throw new IllegalArgumentException("El insumo es obligatorio.");
    }

    return insumoRepository.findById(insumoId)
            .orElseThrow(() -> new EntityNotFoundException(
                    "Insumo no encontrado con id: " + insumoId));
}
    private void validarCantidad(Double cantidad) {
        if (cantidad == null) {
            throw new IllegalArgumentException(
                    "La cantidad por unidad es obligatoria.");
        }
    }
}
