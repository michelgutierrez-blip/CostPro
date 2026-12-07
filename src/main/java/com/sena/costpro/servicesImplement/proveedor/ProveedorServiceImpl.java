package com.sena.costpro.servicesImplement.proveedor;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.costpro.dtos.proveedor.ProveedorDto;
import com.sena.costpro.mappers.proveedor.ProveedorMapper;
import com.sena.costpro.models.proveedor.Proveedor;
import com.sena.costpro.repositoryes.proveedor.ProveedorRepository;
import com.sena.costpro.services.proveedor.ProveedorService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProveedorServiceImpl implements ProveedorService {

    private final ProveedorRepository proveedorRepository;
    private final ProveedorMapper proveedorMapper;

    @Override
    @Transactional
    public ProveedorDto guardar(ProveedorDto proveedorDto) {

        if (proveedorRepository.existsByNombreIgnoreCase(proveedorDto.getNombre().trim())) {
            throw new IllegalArgumentException(
                    "Ya existe un proveedor con el nombre: " + proveedorDto.getNombre());
        }

        Proveedor proveedor = proveedorMapper.convierteaEntidad(proveedorDto);
        proveedor.setNombre(proveedor.getNombre().trim());

        // Valor por defecto cuando no se envía
        if (proveedor.getEstado() == null) {
            proveedor.setEstado(true);
        }

        return proveedorMapper.convierteaDto(proveedorRepository.save(proveedor));
    }

    @Override
    public List<ProveedorDto> listarTodos() {

        return proveedorRepository.findAll().stream()
                .map(proveedorMapper::convierteaDto)
                .toList();
    }

    @Override
    public List<ProveedorDto> listarActivos() {

        return proveedorRepository.findByEstadoTrue().stream()
                .map(proveedorMapper::convierteaDto)
                .toList();
    }

    @Override
    public ProveedorDto consultarPorId(Long id) {

        return proveedorMapper.convierteaDto(buscarPorId(id));
    }

    @Override
    @Transactional
    public ProveedorDto actualizar(Long id, ProveedorDto proveedorDto) {

        Proveedor proveedorEncontrado = buscarPorId(id);

        String nuevoNombre = proveedorDto.getNombre().trim();
        if (!nuevoNombre.equalsIgnoreCase(proveedorEncontrado.getNombre())
                && proveedorRepository.existsByNombreIgnoreCase(nuevoNombre)) {
            throw new IllegalArgumentException("Ya existe un proveedor con el nombre: " + nuevoNombre);
        }

        proveedorEncontrado.setNombre(nuevoNombre);
        proveedorEncontrado.setTelefono(proveedorDto.getTelefono());
        proveedorEncontrado.setCorreo(proveedorDto.getCorreo());
        proveedorEncontrado.setDireccion(proveedorDto.getDireccion());
        proveedorEncontrado.setObservacion(proveedorDto.getObservacion());

        if (proveedorDto.getEstado() != null) {
            proveedorEncontrado.setEstado(proveedorDto.getEstado());
        }

        return proveedorMapper.convierteaDto(proveedorRepository.save(proveedorEncontrado));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {

        Proveedor proveedorEncontrado = buscarPorId(id);

        // Borrado lógico: el proveedor tiene insumos asociados
        proveedorEncontrado.setEstado(false);
        proveedorRepository.save(proveedorEncontrado);
    }

    private Proveedor buscarPorId(Long id) {

        return proveedorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Proveedor no encontrado con id: " + id));
    }

}