package com.sena.costpro.servicesImplement.productos;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.costpro.dtos.productos.ProductoDto;
import com.sena.costpro.mappers.productos.ProductoMapper;
import com.sena.costpro.models.productos.Categoria;
import com.sena.costpro.models.productos.Producto;
import com.sena.costpro.repositoryes.productos.CategoriaRepository;
import com.sena.costpro.repositoryes.productos.ProductoRepository;
import com.sena.costpro.services.productos.ProductoService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    private final ProductoMapper productoMapper;

    @Override
    @Transactional
    public ProductoDto guardar(ProductoDto productoDto) {
        Producto producto = productoMapper.convierteaEntidad(productoDto);

        producto.setId(null);
        producto.setCategoria(buscarCategoriaActiva(productoDto.getCategoriaId()));

        if (producto.getEstado() == null) {
            producto.setEstado(true);
        }

        if (producto.getStock() == null) {
            producto.setStock(0);
        }

        Producto productoGuardado = productoRepository.save(producto);
        return productoMapper.convierteaDto(productoGuardado);
    }

    @Override
    @Transactional
    public List<ProductoDto> listarTodos() {
        return productoRepository.findAll().stream()
                .map(productoMapper::convierteaDto)
                .toList();
    }


    @Override
    @Transactional
    public List<ProductoDto> listarActivos() {
         return productoRepository.findByEstadoTrue().stream()
            .map(productoMapper::convierteaDto)
            .toList();
}


    @Override
    @Transactional
    public ProductoDto consultarPorId(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Producto no encontrado con id: " + id));

        return productoMapper.convierteaDto(producto);
    }

    @Override
    @Transactional
    public ProductoDto actualizar(Long id, ProductoDto productoDto) {
        Producto productoEncontrado = productoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Producto no encontrado con id: " + id));

        productoEncontrado.setNombre(productoDto.getNombre());
        productoEncontrado.setDescripcion(productoDto.getDescripcion());
        productoEncontrado.setPrecioVenta(productoDto.getPrecioVenta());
        productoEncontrado.setUnidadMedida(productoDto.getUnidadMedida());

        if (productoDto.getEstado() != null) {
            productoEncontrado.setEstado(productoDto.getEstado());
        }

        if (productoDto.getStock() != null) {
            productoEncontrado.setStock(productoDto.getStock());
        }

        if (productoDto.getCategoriaId() != null) {
            productoEncontrado.setCategoria(buscarCategoriaActiva(productoDto.getCategoriaId()));
        }

        Producto productoActualizado = productoRepository.save(productoEncontrado);
        return productoMapper.convierteaDto(productoActualizado);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Producto productoEncontrado = productoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Producto no encontrado con id: " + id));

        productoEncontrado.setEstado(false);
        productoRepository.save(productoEncontrado);
    }

    private Categoria buscarCategoriaActiva(Long categoriaId) {
        if (categoriaId == null) {
            throw new IllegalArgumentException("La categoría es obligatoria.");
        }

        Categoria categoria = categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Categoría no encontrada con id: " + categoriaId));

        if (!Boolean.TRUE.equals(categoria.getActiva())) {
            throw new IllegalArgumentException(
                    "No se puede asignar una categoría inactiva.");
        }

        return categoria;
    }
}