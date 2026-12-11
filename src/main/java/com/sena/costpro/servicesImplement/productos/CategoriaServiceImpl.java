
package com.sena.costpro.servicesImplement.productos;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.costpro.dtos.productos.CategoriaDto;
import com.sena.costpro.mappers.productos.CategoriaMapper;
import com.sena.costpro.models.productos.Categoria;
import com.sena.costpro.repositoryes.productos.CategoriaRepository;
import com.sena.costpro.services.productos.CategoriaService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final CategoriaMapper categoriaMapper;

    @Override
    @Transactional
    public CategoriaDto guardar(CategoriaDto categoriaDto) {
        Categoria categoria = categoriaMapper.convierteaEntidad(categoriaDto);

        categoria.setId(null);

        if (categoria.getActiva() == null) {
            categoria.setActiva(true);
        }

        Categoria categoriaGuardada = categoriaRepository.save(categoria);

        return categoriaMapper.convierteaDto(categoriaGuardada);
    }

    @Override
    public List<CategoriaDto> listarTodos() {
        return categoriaRepository.findAll().stream()
                .map(categoriaMapper::convierteaDto)
                .toList();
    }

    // Listar únicamente categorías activas
    @Override
    public List<CategoriaDto> listarActivas() {
        return categoriaRepository.findByActivaTrue().stream()
                .map(categoriaMapper::convierteaDto)
                .toList();
    }

    @Override
    public CategoriaDto consultarPorId(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Categoría no encontrada con id: " + id));

        return categoriaMapper.convierteaDto(categoria);
    }

    @Override
    @Transactional
    public CategoriaDto actualizar(Long id, CategoriaDto categoriaDto) {
        Categoria categoriaEncontrada = categoriaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Categoría no encontrada con id: " + id));

        categoriaEncontrada.setNombre(categoriaDto.getNombre());
        categoriaEncontrada.setDescripcion(categoriaDto.getDescripcion());

        if (categoriaDto.getActiva() != null) {
            categoriaEncontrada.setActiva(categoriaDto.getActiva());
        }

        Categoria categoriaActualizada = categoriaRepository.save(categoriaEncontrada);

        return categoriaMapper.convierteaDto(categoriaActualizada);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Categoria categoriaEncontrada = categoriaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Categoría no encontrada con id: " + id));

        categoriaEncontrada.setActiva(false);
        categoriaRepository.save(categoriaEncontrada);
    }
}
